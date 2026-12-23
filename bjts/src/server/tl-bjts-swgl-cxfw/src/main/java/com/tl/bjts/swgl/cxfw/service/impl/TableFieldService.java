package com.tl.bjts.swgl.cxfw.service.impl;
import com.tl.bjts.swgl.cxfw.dao.TlFxglMapper;
import com.tl.bjts.swgl.cxfw.dao.TlMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.ResultCode;
import com.tl.bjts.swgl.cxfw.model.dto.atfx.*;
import com.tl.common.ext.model.SelParamInfo;
import com.tl.common.ext.utils.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @description 案头分析表结构与字段服务
 * @author: Mamf
 * @date: 2025/11/5 12:15
 */
@Service
public class TableFieldService {

    private static final Logger logger = LoggerFactory.getLogger(DynamicSqlCommonService.class);

    /** 企业类型：生产（免抵退） */
    private static final String QYLX_SC = "1";
    /** 企业类型：外贸（免退税） */
    private static final String QYLX_WM = "2";
    /** 生产专属表名后缀（如 V_ATFX_QLCCX_SCQY、V_ATFX_HWLXT_SCQY） */
    private static final String SUFFIX_SCQY = "_SCQY";
    /** 外贸专属表名后缀（如 V_ATFX_QLCCX_WMQY、V_ATFX_HWLXT_WMQY） */
    private static final String SUFFIX_WMQY = "_WMQY";

    @Resource
    private TlFxglMapper tlFxglMapper;
    @Resource
    private CommonService commonService;
    @Resource
    private DynamicSqlCommonService dynamicSqlCommonService;
    @Resource
    private TlMapper tlCacheMapper;

    /**
     * 按GROUPID分组返回表结构（属性名适配前端要求）
     */
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<TableGroupVO> getAllTableGroup() {
        return getAllTableGroup(null);
    }

    /**
     * 按GROUPID分组返回表结构（属性名适配前端要求）
     * @param qylx 企业类型码（前端直传）：1=生产，2=外贸；传入时过滤非当前类型的专属表，为空时返回全部
     */
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<TableGroupVO> getAllTableGroup(String qylx) {
        // 1. 查询所有有效表（包含GROUPID和GROUPNAME）
        List<TableInfo> allTables = tlCacheMapper.selectAllTables();

        // 1.1 按企业类型过滤专属表（生产/外贸全流程、货物路线图等）
        allTables = filterTablesByQylx(allTables, qylx);

        // 2. 按groupId分组：key=groupId，value=该组下的TableInfo列表
        Map<String, List<TableInfo>> groupMap = allTables.stream()
                .collect(Collectors.groupingBy(TableInfo::getGroupId));

        // 3. 转换为TableGroupVO列表
        List<TableGroupVO> groupVOList = new ArrayList<>();
        for (Map.Entry<String, List<TableInfo>> entry : groupMap.entrySet()) {
            String groupId = entry.getKey(); // 原分组ID
            List<TableInfo> groupTables = entry.getValue();

            // 3.1 构建分组VO：groupId → tableName，groupName → tableCname
            TableGroupVO groupVO = new TableGroupVO();
            groupVO.setTableName(groupId); // 分组ID用tableName字段返回

            // 分组名称用tableCname字段返回（取同组第一个表的groupName）
            if (!groupTables.isEmpty()) {
                groupVO.setTableCname(groupTables.get(0).getGroupName());
            }

            // 3.2 构建该分组下的TableTreeVO列表（单个表的信息）
            List<TableTreeVO> tableTreeVOList = groupTables.stream()
                    .map(tableInfo -> {
                        TableTreeVO treeVO = new TableTreeVO();
                        treeVO.setTableName(tableInfo.getTableName()); // 单个表的表名
                        treeVO.setTableCname(tableInfo.getTableCname()); // 单个表的中文名称
                        // 查询该表的字段列表
                        List<FieldInfo> fields = tlCacheMapper.selectFieldsByTableName(tableInfo.getTableName());
                        treeVO.setFieldList(fields);
                        return treeVO;
                    })
                    .collect(Collectors.toList());

            groupVO.setItems(tableTreeVOList);
            groupVOList.add(groupVO);
        }

        // 4. 按分组名称（tableCname）排序，确保前端展示顺序一致
        groupVOList.sort(Comparator.comparing(TableGroupVO::getTableName));

        return groupVOList;
    }

    /**
     * 按企业类型过滤专属表（企业类型码由前端直传）：
     * 生产(1)仅排除 _WMQY 结尾的外贸专属表；外贸(2)仅排除 _SCQY 结尾的生产专属表；
     * qylx 为空或未知时返回全部（安全兵底）。
     */
    private List<TableInfo> filterTablesByQylx(List<TableInfo> allTables, String qylx) {
        if (StringUtils.isEmpty(qylx) || allTables == null || allTables.isEmpty()) {
            return allTables;
        }
        String excludeSuffix;
        if (QYLX_SC.equals(qylx)) {
            excludeSuffix = SUFFIX_WMQY;
        } else if (QYLX_WM.equals(qylx)) {
            excludeSuffix = SUFFIX_SCQY;
        } else {
            return allTables;
        }
        final String ex = excludeSuffix;
        return allTables.stream()
                .filter(t -> t.getTableName() == null
                        || !t.getTableName().toUpperCase().endsWith(ex))
                .collect(Collectors.toList());
    }

    /**
     * 根据表名查询数据并关联代码表翻译
     * @param dto
     */
    @TargetDataSource(name= MultipleDataSourceHolder.TLTSSH)
    public List<Map<String, Object>> getDataWithCodeTranslate(DynamicQueryDTO dto) {

        String tableName = dto.getTableName();
        String djxh = dto.getDjxh();

        // 1. 白名单表校验
        List<TableInfo> validTables = tlCacheMapper.selectAllTables();
        Set<String> validTableNames = validTables.stream()
                .map(TableInfo::getTableName)
                .collect(Collectors.toSet());
        if (!validTableNames.contains(tableName)) {
            throw new IllegalArgumentException("无效的表名：" + tableName);
        }

        // 2. 查询该表的所有字段配置（用于判断字段类型）
        List<FieldInfo> fieldInfos = tlCacheMapper.selectFieldsByTableName(tableName);
        // 校验searchKey是否为合法字段（防SQL注入）

        if(dto.getSelParamList()!=null){
            for (SelParamInfo selParamInfo : dto.getSelParamList()) {
                String searchKey = selParamInfo.getSelKey();
                boolean isSearchKeyValid = fieldInfos.stream()
                        .anyMatch(f -> f.getFieldName().equals(searchKey));
                if (searchKey != null && !searchKey.isEmpty() && !isSearchKeyValid) {
                    throw new IllegalArgumentException("无效的查询字段：" + searchKey);
                }
            }
        }


        // 3. 动态生成SQL（基础查询+代码表关联）
        StringBuilder sqlBuilder = new StringBuilder();
        sqlBuilder.append("SELECT t.* ");

        // 4. 关联代码表
        Map<String, String> joinTables = new HashMap<>();
        List<FieldInfo> codeFields = fieldInfos.stream()
                .filter(f -> f.getCodeTable() != null && !f.getCodeTable().isEmpty())
                .collect(Collectors.toList());
        for (int i = 0; i < codeFields.size(); i++) {
            FieldInfo field = codeFields.get(i);
            String alias = "ct" + i;
            sqlBuilder.append(String.format(", %s.%s AS %s_name ",
                    alias, field.getNameField(), field.getFieldName()));
            joinTables.put(field.getCodeTable(), alias);
        }
        sqlBuilder.append(" FROM ").append(tableName).append(" t ");
        int index = 0;
        for (FieldInfo field : codeFields) {
            String alias = "ct" + index++;
            sqlBuilder.append(String.format(" LEFT JOIN %s %s ON t.%s = %s.%s ",
                    field.getCodeTable(), alias, field.getFieldName(), alias, field.getCodeField()));
            if(StringUtils.isEmpty(field.getTypeField()) && StringUtils.isEmpty(field.getTypeValue())){
                sqlBuilder.append(String.format(" and %s.%s='%s'",alias,field.getTypeField(),field.getTypeValue()));
            }
        }

        sqlBuilder.append(" WHERE djxh='"+djxh+"'");
        // 5. 新增：拼接WHERE条件（处理searchKey和searchValue）
        if(dto.getSelParamList()!=null){
            for (SelParamInfo selParamInfo : dto.getSelParamList()) {
                String searchKey = selParamInfo.getSelKey();
                String searchValue = selParamInfo.getSelValue();

                if (!StringUtils.isEmpty(searchKey) && !StringUtils.isEmpty(searchValue)) {
                    // 找到查询字段的配置（获取数据类型）
                    FieldInfo searchField = fieldInfos.stream()
                            .filter(f -> f.getFieldName().equals(searchKey))
                            .findFirst()
                            .orElse(null);
                    if (searchField == null) {
                        throw new IllegalArgumentException("查询字段不存在：" + searchKey);
                    }

                    // 根据字段类型处理查询值
                    String whereCondition = buildWhereCondition(
                            searchKey, searchValue, searchField.getDataType());
                    sqlBuilder.append(" and ").append(whereCondition);
                }
            }
        }
        // 6. 执行动态SQL
        String finalSql = sqlBuilder.toString();

        // 7、设置分页参数
        commonService.setPageParam(dto);
        return tlFxglMapper.selectDataWithCodeTranslate(finalSql);
    }


    /**
     * 构建WHERE条件（核心逻辑）
     * @param fieldName 字段名
     * @param value 查询值
     * @param dataType 字段类型（1字符型/2数值型/3日期型/4逻辑型）
     */
    private String buildWhereCondition(String fieldName, String value, Integer dataType) {
        // 处理区间查询（逗号分隔）
        String[] values = value.split(",");
        StringBuilder condition = new StringBuilder();

        // 字段名加表别名（t.字段名）
        String qualifiedField = "t." + fieldName;

        // 根据数据类型格式化值（加引号或转换日期）
        Function<String, String> formatValue = val -> {
            if (dataType == 1 || dataType == 3 || dataType == 4) {
                // 字符型、日期型、逻辑型：加单引号
                return "'" + val.replace("'", "''") + "'"; // 转义单引号防注入
            } else {
                // 数值型：直接使用
                return val;
            }
        };

        // 处理日期型字段（转换为数据库兼容格式，如yyyy-MM-dd）
        if (dataType == 3) {
            Function<String, String> formatDate = val -> {
                try {
                    // 假设前端传入格式为yyyy-MM-dd，转换为数据库日期格式
                    LocalDate.parse(val, DateTimeFormatter.ISO_LOCAL_DATE);
                    return "'" + val + "'"; // 合法日期直接加引号
                } catch (Exception e) {
                    throw new IllegalArgumentException("日期格式错误，应为yyyy-MM-dd：" + val);
                }
            };
            formatValue = formatDate; // 覆盖格式器为日期专用
        }

        // 构建条件
        if (values.length == 1) {
            // 单值：模糊匹配（字符型）或精确匹配（其他类型）
            String formattedVal = formatValue.apply(values[0]);
            if (dataType == 1) {
                // 字符型：模糊查询
                condition.append(qualifiedField).append(" LIKE '%").append(values[0].replace("'", "''")).append("%'");
            } else {
                // 其他类型：精确匹配
                condition.append(qualifiedField).append(" = ").append(formattedVal);
            }
        } else if (values.length == 2) {
            // 双值：区间查询（>左值 AND <右值）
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
     * 动态查询数据信息
     */
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<Map<String, Object>> getDynamicDataList(DynamicQueryDTO dto) {
        if(StringUtils.isEmpty(dto.getDjxh())){
            throw new BusinessException(ResultCode.REQ_DATA_ERROR);
        }
        String tableName = dto.getTableName().toUpperCase();
        try {
            // 1. 表名校验
            List<TableInfo> validTables = dynamicSqlCommonService.validateTableName(tableName);

            // 2. 查询字段校验，获取字段配置
            List<FieldInfo> fieldInfos = dynamicSqlCommonService.validateQueryFields(tableName, dto.getSelParamList());

            // 3. 构建动态SQL（TABLE_TYPE=5 的内联视图需带表配置取XML片段SQL）
            TableInfo tableInfo = validTables.stream()
                    .filter(t -> t.getTableName().equals(tableName))
                    .findFirst().orElse(null);
            String finalSql = dynamicSqlCommonService.buildDynamicSql(dto, fieldInfos, tableInfo);

            // 4. 原有分页逻辑
            commonService.setPageParam(dto);

            //金山数据库没有权限创建视图，所以目前暂时只针对金山数据表创新进行内联表配置，
            //后续如果其他表也需要支持这种配置方式，可以扩展tableSchema，增加数据源前缀
            if(tableInfo != null && DynamicSqlCommonService.TABLE_TYPE_INLINE_VIEW.equals(tableInfo.getTableType())) {
                MultipleDataSourceHolder.setDBType(MultipleDataSourceHolder.JSXT);
            }
            return tlFxglMapper.selectDataWithCodeTranslate(finalSql);
        } catch (IllegalArgumentException | BusinessException e) {
            logger.error("动态查询参数异常，表名：{}", tableName, e);
            throw e;
        } catch (Exception e) {
            logger.error("动态查询系统异常，表名：{}", tableName, e);
            throw new BusinessException("数据查询失败，请联系管理员");
        }
    }
}