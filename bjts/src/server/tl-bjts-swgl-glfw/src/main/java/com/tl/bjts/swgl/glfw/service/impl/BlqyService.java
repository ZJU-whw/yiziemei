package com.tl.bjts.swgl.glfw.service.impl;

import com.tl.bjts.swgl.glfw.dao.FgBlqyInfoMapper;
import com.tl.bjts.swgl.glfw.dao.NoticeMapper;
import com.tl.bjts.swgl.glfw.dao.TlMapper;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.domain.FgBlqyInfo;
import com.tl.bjts.swgl.glfw.model.dto.BlqyxxwhDTO;
import com.tl.bjts.swgl.glfw.model.dto.IdsDTO;
import com.tl.bjts.swgl.glfw.model.dto.notice.NoticeUpdateDTO;
import com.tl.bjts.swgl.glfw.model.vo.CktmsdabVO;
import com.tl.bjts.swgl.glfw.model.vo.SysUserVO;
import com.tl.bjts.swgl.glfw.utils.DateUtilSelf;
import com.tl.bjts.swgl.glfw.utils.SnippetUtils;
import com.tl.bjts.swgl.glfw.utils.TlConstUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.checkerframework.checker.units.qual.A;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 作者:     zhouxi
 * 创建时间： 2020-01-13
 * 描述：
 */
@Service
public class BlqyService {
    private  final Logger logger = LoggerFactory.getLogger(BlqyService.class);
    //事件类型-目前采用硬编码
    String sjlxArr[] = new String[]{"1","2","3","4","9"};
    //风险级别-目前采用硬编码
    String fxjbArr[] = new String[]{"1","2","3"};

    @Autowired
    FgBlqyInfoMapper blqyInfoMapper;

    @Autowired
    CommonService commonService;

    @Autowired
    TlMapper tlMapper;

    @Autowired
    NoticeMapper noticeMapper;

    @Transactional
    public int updateBlay(BlqyxxwhDTO dto){
        int count;
        FgBlqyInfo blqyInfo=new FgBlqyInfo();
        boolean isexist=false;
        if (dto.getId()!=null ){
            blqyInfo= blqyInfoMapper.selectByPrimaryKey(dto.getId());
            if (blqyInfo!=null){
                isexist=true;
            }
        }
        BeanUtils.copyProperties(dto,blqyInfo);
        blqyInfo.setNsrSwjgDm(dto.getNsr_swjg_dm());
        blqyInfo.setLrr(commonService.getCurrentUser().getCzryDm());
        blqyInfo.setLrrq(new Date());
        blqyInfo.setSwjgDm(commonService.getCurrentUser().getSwjgDm());
        if (!isexist){
            blqyInfo.setYxbz("Y");
            blqyInfo.setId(commonService.nextVal("fg_blqy_info"));
            count= blqyInfoMapper.insertSelective(blqyInfo);
        }else {
            count= blqyInfoMapper.updateByPrimaryKeySelective(blqyInfo);
        }
        return count;
    }

    @Transactional
    public int delBlay(IdsDTO dto){
        int count=0;
        String idsArr[] = dto.getIds().split(",");
        for (String id : idsArr){
            int r=blqyInfoMapper.deleteByPrimaryKey(Long.parseLong(id));
            count=count+r;
        }
        return count;
    }

    /**
     * 批量导入excel
     * @param excels
     */
    public void importExcel(List<String[]> excels) {
        List<BlqyxxwhDTO> list = excelToBlqyxxwhDTO(excels);
        if(!CollectionUtils.isEmpty(list)){
            for(BlqyxxwhDTO dto : list){
                updateBlay(dto);
            }
        }
    }

    /**
     * 将Excel 转换成 BlqyxxwhDTO 类
     * @param excels  excels数据
     * @return List<BlqyxxwhDTO>
     */
    private List<BlqyxxwhDTO> excelToBlqyxxwhDTO(List<String[]> excels) {
        BlqyxxwhDTO model;
        List<BlqyxxwhDTO> models=new ArrayList<>();
        try {
            if (excels==null||excels.size()<2){
                throw new BusinessException("未获取到excel中数据，请检查导入文件");
            }
            for(int i=0;i<excels.size();i++){
                if(i==0){
                    continue;
                }
                String[] excel = excels.get(i);
                model = new BlqyxxwhDTO();

                if(StringUtils.isBlank(excel[0])){ //海关代码
                    String errmsg="第"+(i+1)+"行，第1列海关代码不允许为空";
                    throw new BusinessException(errmsg);
                }else{
                    //校验长度
                    SnippetUtils.checkLength(excel[0],"第"+(i+1)+"行，第1列海关代码",20);
                    //校验合法性
                    check(excel[0],"2",i);
                    model.setQyhgdm(excel[0].toUpperCase());
                }

                if(StringUtils.isBlank(excel[1])){//纳税人识别号
                    String errmsg="第"+(i+1)+"行，第2列纳税人识别号不允许为空";
                    throw new BusinessException(errmsg);
                }else{
                    SnippetUtils.checkLength(excel[1],"第"+(i+1)+"行，第2列纳税人识别号",21);
                    //校验合法性
                    check(excel[1],"1",i);
                    model.setNsrsbh(excel[1].toUpperCase());
                }

                if(StringUtils.isBlank(excel[2])){ //事件类型
                    String errmsg="第"+(i+1)+"行，第3列事件类型不允许为空";
                    throw new BusinessException(errmsg);
                }else{
                    //校验长度
                    SnippetUtils.checkLength(excel[2],"第"+(i+1)+"行，第3列事件类型",2);
                    //校验事件类型的合法性
                    checkSjlx(excel[2],i);
                    model.setSjlx(excel[2]);
                }

                if(!StringUtils.isBlank(excel[3])){//不良信息内容
                    //校验长度
                    SnippetUtils.checkLength(excel[3],"第"+(i+1)+"行，第4列不良信息内容",200);
                    model.setBlxxnr(excel[3]);
                }

                if(StringUtils.isBlank(excel[4])){ //纳税人税务机关代码
                    String errmsg="第"+(i+1)+"行，第5列纳税人税务机关代码不允许为空";
                    throw new BusinessException(errmsg);
                } else{
                    //校验长度
                    SnippetUtils.checkLength(excel[4],"第"+(i+1)+"行，第5列纳税人税务机关代码",11);
                    //校验合法性
                    check(excel[4],"3",i);
                    model.setNsr_swjg_dm(excel[4]);
                }

                if(StringUtils.isBlank(excel[5])){ //风险级别
                    String errmsg="第"+(i+1)+"行，第6列风险级别不允许为空";
                    throw new BusinessException(errmsg);
                } else{
                    //校验长度
                    SnippetUtils.checkLength(excel[5],"第"+(i+1)+"行，第6列风险级别",2);
                    //校验风险级别的合法性
                    checkFxjb(excel[5],i);
                    model.setFxjb(excel[5]);
                }

                if(StringUtils.isNotBlank(excel[6])){//风险描述
                    //校验长度
                    SnippetUtils.checkLength(excel[6],"第"+(i+1)+"行，第7列风险描述",200);
                    model.setFxms(excel[6]);
                }

                if(StringUtils.isNotBlank(excel[7])){ //风险日期起
                    try{
                        Date date = DateUtilSelf.transferString2Date(excel[7], DateUtilSelf.getPattern());
                        model.setRqq(date);
                    }catch (BusinessException e){
                        throw new BusinessException("第"+(i+1)+"行，第8列风险日期起-" + e.getMsg());
                    }
                }
                if(StringUtils.isNotBlank(excel[8])){ //风险日期止
                    try{
                        Date date = DateUtilSelf.transferString2Date(excel[8], DateUtilSelf.getPattern());
                        model.setRqz(date);
                    }catch (BusinessException e){
                        throw new BusinessException("第"+(i+1)+"行，第9列风险日期止-" + e.getMsg());
                    }
                }
                if(StringUtils.isNotBlank(excel[9])){ //备注
                    //校验长度
                    SnippetUtils.checkLength(excel[9],"第"+(i+1)+"行，第10列备注",200);
                    model.setBz(excel[9]);
                }
                models.add(model);
            }
        }catch (Exception e){
            logger.error("不良企业维护-Excel数据处理发生异常：{}",e.getMessage(),e);
            throw new BusinessException(e.getMessage());
        }
        return models;
    }

    /**
     * 校验对象的合法性
     * @param checkObj  校验对象，可以是纳税人识别号或者企业海关代码，税务机关代码
     * @param checkType  校验类型  1、税号  2、海关代码  3、税务机关代码
     * @param num  excel的行数
     */
    public void check(String checkObj,String checkType,int num){
        if(checkType.equals("1")){
            CktmsdabVO cktmsdabVO = tlMapper.getNsrxxByNsrsbh(checkObj.toUpperCase());
            if(cktmsdabVO == null){
                String errmsg = "第" +(num+1) + "行，第2列纳税人识别号不存在，请检查。";
                throw new BusinessException(errmsg);
            }
        }else if(checkType.equals("2")){
            CktmsdabVO cktmsdabVO = tlMapper.getNsrxxByQyhgdm(checkObj.toUpperCase());
            if(cktmsdabVO == null){
                String errmsg = "第" +(num+1) + "行，第1列海关代码不存在，请检查。";
                throw new BusinessException(errmsg);
            }
        }else if(checkType.equals("3")){
            String swjgMc = noticeMapper.getSwjgmcBySwjgdm(checkObj);
            if(StringUtils.isBlank(swjgMc)){
                String errmsg = "第" +(num+1) + "行，第5列纳税人税务机关代码不存在，请检查。";
                throw new BusinessException(errmsg);
            }
        }
    }

    /**
     * 校验事件类型
     * @param checkObj  校验对象
     * @param num excel的行数
     */
    public void checkSjlx(String checkObj,int num){
        if(!SnippetUtils.judgeArrContainElement(sjlxArr,checkObj)){
            String errmsg = "第" +(num+1) + "行，第3列事件类型不符合规范，输入的范围为(1、2、3、4、9)的一种。";
            throw new BusinessException(errmsg);
        }
    }

    /**
     * 校验风险级别
     * @param checkObj  校验对象
     * @param num excel的行数
     */
    public void checkFxjb(String checkObj,int num){
        if(!SnippetUtils.judgeArrContainElement(fxjbArr,checkObj)){
            String errmsg = "第" +(num+1) + "行，第6列风险级别不符合规范，输入的范围为(1、2、3)的一种。";
            throw new BusinessException(errmsg);
        }
    }
}
