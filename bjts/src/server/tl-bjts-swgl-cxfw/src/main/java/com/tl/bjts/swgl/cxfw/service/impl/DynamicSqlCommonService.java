package com.tl.bjts.swgl.cxfw.service.impl;

import com.tl.bjts.swgl.cxfw.dao.TlMapper;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.DynamicQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.FieldInfo;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.TableInfo;
import com.tl.bjts.swgl.cxfw.utils.TlUtils;
import com.tl.common.ext.model.SelParamInfo;
import org.apache.ibatis.parsing.XNode;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;
/**
 * @description 动态SQL构建公共服务，封装共通逻辑
 * @author: Mamf
 * @date: 2025/11/10 17:01
 */
@Component
public class DynamicSqlCommonService {

    private static final Logger logger = LoggerFactory.getLogger(DynamicSqlCommonService.class);

    @Autowired
    private TlMapper tlCacheMapper;

    @Autowired
    private SqlSessionFactory sqlSessionFactory;

    /** 表配置(TABLE_TYPE)=5：内联视图（不建物理视图，SQL 配置在 AtfxInlineViewMapper.xml，查询时拼为 FROM (SQL) t 派生表） */
    public static final String TABLE_TYPE_INLINE_VIEW = "5";

    /** 内联视图 SQL 片段的 MyBatis 固定命名空间前缀：完整片段id = 前缀 + 表配置TABLE_SCHEMA短码 */
    public static final String INLINE_VIEW_FRAGMENT_PREFIX = "atfx.inline.";

    /**
     * 公共方法：表名校验
     * @param tableName 待校验表名
     * @return 合法的表信息列表
     * @throws IllegalArgumentException 表名无效时抛出
     */
    public List<TableInfo> validateTableName(String tableName) {
        List<TableInfo> validTables = tlCacheMapper.selectAllTables();
        Set<String> validTableNames = validTables.stream()
                .map(TableInfo::getTableName)
                .collect(Collectors.toSet());
        if (!validTableNames.contains(tableName)) {
            throw new IllegalArgumentException("无效的表名：" + tableName);
        }
        return validTables;
    }

    /**
     * 公共方法：校验查询字段合法性
     * @param tableName 表名
     * @param selParamList 查询参数列表
     * @return 表的字段配置列表
     * @throws IllegalArgumentException 字段无效时抛出
     */
    public List<FieldInfo> validateQueryFields(String tableName, List<SelParamInfo> selParamList) {
        List<FieldInfo> fieldInfos = tlCacheMapper.selectFieldsByTableName(tableName);
        if (selParamList != null) {
            for (SelParamInfo selParamInfo : selParamList) {
                String searchKey = selParamInfo.getSelKey();
                boolean isSearchKeyValid = fieldInfos.stream()
                        .anyMatch(f -> f.getFieldName().equals(searchKey));
                if (searchKey != null && !searchKey.isEmpty() && !isSearchKeyValid) {
                    throw new IllegalArgumentException("无效的查询字段：" + searchKey);
                }
            }
        }
        return fieldInfos;
    }

    /**
     * 公共核心方法：构建带代码表关联的动态SQL
     * @param dto 查询参数DTO
     * @param fieldInfos 表字段配置
     * @param tableInfo 表配置（TABLE_TYPE=5 时从XML取内联视图SQL；可为null按物理表处理）
     * @return 构建完成的SQL
     */
    public String buildDynamicSql(DynamicQueryDTO dto, List<FieldInfo> fieldInfos, TableInfo tableInfo) {
        String tableName = dto.getTableName();
        String djxh = dto.getDjxh();
        List<SelParamInfo> selParamList = dto.getSelParamList();

        // 1. 准备好和代码表关联的字段
        List<FieldInfo> codeFields = fieldInfos.stream()
                .filter(f -> f.getCodeTable() != null && !f.getCodeTable().isEmpty())
                .collect(Collectors.toList());

        // 2. 构建SELECT子句：处理日期字段格式化
        String selectClause = buildSelectClauseWithDateFormat(fieldInfos,codeFields);
        StringBuilder sqlBuilder = new StringBuilder(selectClause);



        // FROM 数据源：类型5内联视图取XML配置的片段SQL拼为派生表（应用账号无跨schema建视图权限时的替代方案），其余为物理表/视图名
        String fromSource = tableName;
        if (tableInfo != null && TABLE_TYPE_INLINE_VIEW.equals(tableInfo.getTableType())) {
            fromSource = "( " + resolveInlineViewSql(tableInfo) + " )";
        }
        sqlBuilder.append(" FROM ").append(fromSource).append(" t ");

        // 拼接代码表JOIN语句和类型过滤
        int index = 0;
        for (FieldInfo field : codeFields) {
            String alias = "ct" + index++;
            sqlBuilder.append(String.format(" LEFT JOIN %s %s ON t.%s = %s.%s ",
                    field.getCodeTable(), alias, field.getFieldName(), alias, field.getCodeField()));
            if (!StringUtils.isEmpty(field.getTypeField()) && !StringUtils.isEmpty(field.getTypeValue())) {
                sqlBuilder.append(String.format(" and %s.%s='%s'", alias, field.getTypeField(), field.getTypeValue()));
            }
        }

        // 3. 拼接djxh基础条件
        if("ATFX_HD_YS_BQYHDXX".equals(tableName)){
            sqlBuilder.append(" WHERE ghfdjxh='").append(djxh).append("'");
        }else {
            sqlBuilder.append(" WHERE djxh='").append(djxh).append("'");
        }


        // 4. 拼接多查询条件
        if (selParamList != null) {
            for (SelParamInfo selParamInfo : selParamList) {
                String searchKey = selParamInfo.getSelKey();
                String searchValue = selParamInfo.getSelValue();
                if (!StringUtils.isEmpty(searchKey) && !StringUtils.isEmpty(searchValue)) {
                    FieldInfo searchField = fieldInfos.stream()
                            .filter(f -> f.getFieldName().equals(searchKey))
                            .findFirst()
                            .orElseThrow(() -> new IllegalArgumentException("查询字段不存在：" + searchKey));
                    String whereCondition = buildWhereCondition(searchKey, searchValue, searchField,codeFields);
                    sqlBuilder.append(" and ").append(whereCondition);
                }
            }
        }

        String finalSql;
        if(tableName.equals("V_ATFX_QLCCX_SCQY") || tableName.equals("V_ATFX_QLCCX_WMQY")){
             finalSql = sqlBuilder.toString()+" order by t.ckbgdh";
        }else if(tableName.equals("V_ATFX_YHCYDCL")){
             // 异地核查疑点及处理情况：distinct 关联视图无可用 ROWID，按所属期+批次排序
             finalSql = sqlBuilder.toString()+" order by t.ssq, t.sbpc";
        }else if(tableName.equals("V_ATFX_HWLXT_SCQY")||tableName.equals("V_ATFX_HWLXT_WMQY")){
            finalSql =  sqlBuilder.toString();
        }else {
             finalSql = sqlBuilder.toString()+" order by t.ROWID";
        }

        if(!StringUtils.isEmpty(dto.getOrderSql())){
            finalSql = "select * from ("+finalSql+") order by "+dto.getOrderSql();
        }

        logger.info("构建动态SQL：{}", finalSql);
        return finalSql;
    }

    /**
     * 取内联视图SQL：短码存于表配置TABLE_SCHEMA，完整片段id = INLINE_VIEW_FRAGMENT_PREFIX + 短码，
     * 片段本体维护在 AtfxInlineViewMapper.xml（随代码进版本库，不落库）。
     * MyBatis 3.5.x 中 Configuration.getSqlFragments() 返回 Map&lt;String, XNode&gt;，直接取节点文本
     */
    private String resolveInlineViewSql(TableInfo tableInfo) {
        String shortCode = tableInfo.getTableSchema();
        if (StringUtils.isEmpty(shortCode)) {
            throw new BusinessException("内联视图未配置SQL短码(TABLE_SCHEMA)：" + tableInfo.getTableName());
        }
        String code = shortCode.toUpperCase();
        Map<String, XNode> fragments = sqlSessionFactory.getConfiguration().getSqlFragments();
        XNode fragment = fragments.get(INLINE_VIEW_FRAGMENT_PREFIX + code);
        if (fragment == null) {
            // 兼容片段id未带命名空间前缀注册的情况
            fragment = fragments.get(code);
        }
        if (fragment == null) {
            throw new BusinessException("内联视图SQL未配置（缺少XML片段 " + INLINE_VIEW_FRAGMENT_PREFIX + code + "）：" + tableInfo.getTableName());
        }
        String inlineSql = fragment.getNode().getTextContent().trim();
        // 防御结尾分号（子查询内不允许）
        if (inlineSql.endsWith(";")) {
            inlineSql = inlineSql.substring(0, inlineSql.length() - 1);
        }
        if (!inlineSql.toUpperCase().startsWith("SELECT")) {
            throw new BusinessException("内联视图SQL片段必须以SELECT开头：" + INLINE_VIEW_FRAGMENT_PREFIX + code);
        }
        return inlineSql;
    }

    /**
     * 公共方法：构建查询条件（原核心逻辑复用）
     */
    public String buildWhereCondition(String fieldName, String value, FieldInfo searchField, List<FieldInfo> codeFields) {
        Integer dataType = searchField.getDataType();
        String ywms = searchField.getYwms();

        String[] values = value.split(",");
        StringBuilder condition = new StringBuilder();

        String qualifiedField;
        if(TlUtils.ATFX_DICT_FIELD_FLAG.equals(ywms)){
            /*
             * 循环配置字典表字段，并且通过解析字典表的字段，与查询字段去掉固定后缀后5个字符“_NAME”之后相匹配的缺点字典表的编号，
             * 通过编号指定对应字典的别名
             */
            int i=0;
            for (FieldInfo codeField : codeFields) {
                if(codeField.getFieldName().equals(fieldName.substring(0, fieldName.length() - 5))){
                    break;
                }else {
                    i++;
                }
            }
            String alias = "ct" + i;
            qualifiedField = alias+"."+searchField.getNameField();
        }else {
            qualifiedField = "t." + fieldName;
            //日期型
            if(dataType == 3 && !TlUtils.ATFX_DATATIME_FIELD_FLAG.equalsIgnoreCase(ywms)){
                qualifiedField = "trunc("+qualifiedField+")";
            }

        }

        Function<String, String> formatValue = val -> {
            if (dataType == 1 || dataType == 3 || dataType == 4) {
                return "'" + val.replace("'", "''") + "'";
            } else {
                return val;
            }
        };

        if (dataType == 3) {
            Function<String, String> formatDate = val -> {
                try {
                    LocalDate.parse(val, DateTimeFormatter.ISO_LOCAL_DATE);
                    return "date'" + val + "'";
                } catch (Exception e) {
                    throw new IllegalArgumentException("日期格式错误，应为yyyy-MM-dd：" + val);
                }
            };
            formatValue = formatDate;
        }

        if (values.length == 1) {
            String formattedVal = formatValue.apply(values[0]);
            if (dataType == 1) {
                condition.append(qualifiedField).append(" LIKE '%").append(values[0].replace("'", "''")).append("%'");
            } else {
                condition.append(qualifiedField).append(" = ").append(formattedVal);
            }
        } else if (values.length == 2) {
            String leftVal = formatValue.apply(values[0]);
            String rightVal = formatValue.apply(values[1]);
            condition.append(qualifiedField).append(" >= ").append(leftVal)
                    .append(" AND ").append(qualifiedField).append(" <= ").append(rightVal);
        } else {
            throw new BusinessException("查询值格式错误，最多支持2个值（逗号分隔）：" + value);
        }
        return condition.toString();
    }


    /**
     * 构建SELECT子句：日期型字段（DATATYPE=3）格式化
     */
    private String buildSelectClauseWithDateFormat(List<FieldInfo> fieldInfos, List<FieldInfo> codeFields) {
        if (CollectionUtils.isEmpty(fieldInfos)) {
            throw new RuntimeException("无字段配置信息，无法构建查询语句");
        }

        // 遍历字段，拼接每个字段的查询表达式
        AtomicInteger index= new AtomicInteger(0);
        String fieldSql = fieldInfos.stream()
                .map(field -> {
                    String fieldName = field.getFieldName();
                    Integer dataType = field.getDataType();

                    // 日期型字段（DATATYPE=3）格式化
                    if (dataType != null && dataType == 3) {
                        return formatDateField("t", fieldName,field.getYwms());
                    }


                    String ywms = field.getYwms();
                    String qualifiedField;
                    if(TlUtils.ATFX_DICT_FIELD_FLAG.equals(ywms)){
                        String alias = "ct" + (index.getAndIncrement());
                        qualifiedField = alias+"."+field.getNameField() +" as "+fieldName;
                    }else {
                        qualifiedField = "t." + fieldName;
                    }
                    // 非日期字段直接查询
                    return qualifiedField;
                })
                .collect(Collectors.joining(", "));

        return "SELECT " + fieldSql;
    }

    /**
     * 根据数据库类型格式化日期字段
     * @param tableAlias 表别名（这里是t）
     * @param fieldName 日期字段名
     * @param ywms 格式化字符
     * @return 格式化后的字段查询语句
     */
    private String formatDateField(String tableAlias, String fieldName, String ywms) {
        String qualifiedField = tableAlias + "." + fieldName;
        if(!StringUtils.isEmpty(ywms)){
            if(TlUtils.ATFX_DATATIME_FIELD_FLAG.equalsIgnoreCase(ywms)){
                return String.format("TO_CHAR(%s, 'YYYY-MM-DD HH24:MI:SS') AS %s", qualifiedField,fieldName);
            }else {
                return String.format("TO_CHAR(%s, '%s') AS %s", qualifiedField,ywms,fieldName);
            }
        }else {
            return String.format("TO_CHAR(%s, 'YYYY-MM-DD') AS %s", qualifiedField, fieldName);
        }
    }
}