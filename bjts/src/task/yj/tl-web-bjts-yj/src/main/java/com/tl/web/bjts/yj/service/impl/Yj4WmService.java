package com.tl.web.bjts.yj.service.impl;

import com.tl.web.bjts.yj.conf.MyAppConfig;
import com.tl.web.bjts.yj.dao.YjMapper;
import com.tl.web.bjts.yj.datasource.MultipleDataSourceHolder;
import com.tl.web.bjts.yj.model.TaskVo;
import com.tl.web.bjts.yj.model.YjPramDTO;
import com.tl.web.bjts.yj.model.YjzbCodeEnum;
import com.tl.web.bjts.yj.model.WsbWaxx121Ctx;
import com.tl.web.bjts.yj.model.domain.DmGbcodeModel;
import com.tl.web.bjts.yj.model.domain.DmXzqhModel;
import com.tl.web.bjts.yj.model.domain.HgcodeXzqhModel;
import com.tl.web.bjts.yj.model.vo.*;
import com.tl.web.bjts.yj.service.IYjService;
import com.tl.web.bjts.yj.service.LocalCache;
import com.tl.web.bjts.yj.utils.ConstUtil;
import com.tl.web.bjts.yj.utils.Tools;
import org.apache.commons.lang3.StringUtils;
import org.apache.shiro.util.CollectionUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @Author：Mamf
 * @Date: 2017/12/29.
 * @Description:
 */
@Service
public class Yj4WmService extends IYjService{

    private Logger logger = LoggerFactory.getLogger(Yj4WmService.class);

    /** 127 业务员备注关键字：企业填报的备注中一定含「业务员」三个字 */
    private static final String YWY_BIZMANAGER_TAG = "业务员";

    /** 127 证件号码候选格式：18 位身份证，前 17 位为数字，末位为数字或 X */
    private static final Pattern YWY_ZJHM_PATTERN = Pattern.compile("[0-9]{17}[0-9X]");

    /** 127 证件号码格式不正确时，预警文案中展示的最大长度，避免超长备注文本撑爆落库字段 */
    private static final int YWY_INVALID_ZJHM_MAX_LEN = 50;

    private static final int YWY_VALID_ZJHM_MIN_LEN = 8;

    /** 127 证件号码最大长度（非身份证的宽松类型上限，超过视为非证件号） */
    private static final int YWY_ZJHM_MAX_LEN = 20;

    /** 127 备注分隔符：冒号、逗号、顿号、分号、斜杠、竖线及空白，用于切分证件号与尾随备注内容 */
    private static final Pattern YWY_BZ_SPLIT_PATTERN = Pattern.compile("[:：,，、;；/|\\s]+");

    /** 127 护照证件号形状：1~2 位字母 + 5~8 位数字 */
    private static final Pattern YWY_PASSPORT_PATTERN = Pattern.compile("[A-Z]{1,2}[0-9]{5,8}");

    /** 127 连续字母数字串：遇到非字母/数字即截断，用于从粘连文本中捞出护照/其它证件号 */
    private static final Pattern YWY_ALNUM_PATTERN = Pattern.compile("[0-9A-Z]+");

    /** 127 业务员姓名为空时的统一展示文案（与企业端、税务端列表口径一致） */
    private static final String YWY_NAME_EMPTY_SHOW = "—";

    /** 127 出口日期采集下限（yyyy-MM-dd）：独立于 121 的取数口径，仅采集该日期及之后的报关单 */
    private static final String CKRQ_START_127 = "2026-11-01";

    @Resource
    YjMapper yjMapper;

    @Resource
    Yj4TssbService yj4TssbService;

    @Resource
    LocalCache localCache;

    @Override
    protected void executeNewYjProcess(TaskVo ysxx, Map<String, String> swjgYjDicCodeMap, Map<String, YjzbItemVo> yjzbItemMap, Map yjBmdMap, Map<String, Long> tbpcMap) {
        boolean isClosedYjBreak = MyAppConfig.isClosedYjBreak;

        yj4TssbService.executeNewYjProcess(ysxx, swjgYjDicCodeMap, yjzbItemMap, yjBmdMap, tbpcMap);

        //新企业首次出口
        if(isQyYj(swjgYjDicCodeMap.get(IYjService.YjTypeEnterprise))
                ||!isClosedYjBreak){

            ysxx.setYjType(IYjService.YjTypeEnterprise);//用于通过该大类预警代码获取适用企业、适用税务标志

            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z10301.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z10301.getCode(),YjzbCodeEnum.Z10301.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z10301.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z10301.getCode());


                Integer score=Integer.parseInt(yjzbItemVo.getScore());


                checkFirstTsck10301(ysxx,tbpcMap,yjBmdMap,score);


            }

        }

        //已确认征/免税出口业务申报退税
        if(isQyYj(swjgYjDicCodeMap.get(IYjService.YjTypeCqwsb))
                ||!isClosedYjBreak){

            ysxx.setYjType(IYjService.YjTypeCqwsb);

            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z11701.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z11701.getCode(),YjzbCodeEnum.Z11701.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z11701.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z11701.getCode());

                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkCqwsbQrStatus(ysxx,tbpcMap,yjBmdMap,score);
            }

            //11702: 可退税数据超期未确认预警
            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z11702.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z11702.getCode(),YjzbCodeEnum.Z11702.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z11702.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z11702.getCode());

                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkCqwsbOverdue11702(ysxx,tbpcMap,yjBmdMap,score);
            }

            //11703: 免税数据超期未确认预警
            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z11703.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z11703.getCode(),YjzbCodeEnum.Z11703.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z11703.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z11703.getCode());

                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkCqwsbOverdue11703(ysxx,tbpcMap,yjBmdMap,score);
            }


        }


        //2.预警类型(新增供应商)
        if(isQyYj(swjgYjDicCodeMap.get(IYjService.YjTypeSupplier))
                ||!isClosedYjBreak){

            ysxx.setYjType(IYjService.YjTypeSupplier);

            logger.info("【执行预警指标：{}】",IYjService.YjTypeSupplier);
            checkGhqy102All(ysxx,tbpcMap,yjBmdMap,yjzbItemMap);

            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z10203.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z10203.getCode(),YjzbCodeEnum.Z10203.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z10203.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z10203.getCode());

                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkGhqy10203(ysxx,tbpcMap,yjzbItemVo.getP1val(),yjBmdMap,score);
            }
        }


        //3.预警类型(异常供货商)
        if((isQyYj(swjgYjDicCodeMap.get(IYjService.YjTypeYcghs))
                ||!isClosedYjBreak)){

            ysxx.setYjType(IYjService.YjTypeYcghs);//用于通过该大类预警代码获取适用企业、适用税务标志

            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z10701.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z10701.getCode(),YjzbCodeEnum.Z10701.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z10701.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z10701.getCode());

                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkYcghs10701(ysxx,tbpcMap,yjzbItemVo.getP1val(),yjBmdMap,score);
            }

            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z10703.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z10703.getCode(),YjzbCodeEnum.Z10703.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z10703.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z10703.getCode());

                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkYcghs10703(ysxx,tbpcMap,yjzbItemVo.getP1val(),yjBmdMap,score);
            }
        }



        //6.供货企业函调异常
        if(isQyYj(swjgYjDicCodeMap.get(IYjService.YjTypeGhqyhd))
                ||!isClosedYjBreak){

            ysxx.setYjType(IYjService.YjTypeGhqyhd);

            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z11103.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z11103.getCode(),YjzbCodeEnum.Z11103.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z11103.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z11103.getCode());

                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkGhqyhd11103(ysxx,tbpcMap,yjzbItemVo.getP1val(),yjBmdMap,score);
            }
        }


        //10.预警类型(货源地与供货商税号不一致)
        if(isQyYj(swjgYjDicCodeMap.get(IYjService.YjTypeHydGhfshDiffer))
                ||!isClosedYjBreak){

            ysxx.setYjType(IYjService.YjTypeHydGhfshDiffer);

            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z10401.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z10401.getCode(),YjzbCodeEnum.Z10401.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z10401.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z10401.getCode());

                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkHydbyz10401(ysxx,tbpcMap,yjzbItemVo.getP1val(),yjBmdMap,score);
            }

        }



        if(isQyYj(swjgYjDicCodeMap.get(IYjService.YjTypeSbhtzb))
                ||!isClosedYjBreak){
            ysxx.setYjType(IYjService.YjTypeSbhtzb);//用于通过该大类预警代码获取适用企业、适用税务标志
            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z11901.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z11901.getCode(),YjzbCodeEnum.Z11901.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z11901.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z11901.getCode());

                Integer score=Integer.parseInt(yjzbItemVo.getScore());
                checkSbhTzb11901(ysxx,tbpcMap,yjBmdMap,score);
            }
        }

        //6,非金华地区义务报关预警
        if((isQyYj(swjgYjDicCodeMap.get(IYjService.YjTypeYwBgd)) ||!isClosedYjBreak)){

            ysxx.setYjType(IYjService.YjTypeYwBgd);

            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z12001.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z12001.getCode(),YjzbCodeEnum.Z12001.getMsg());


                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z12001.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z12001.getCode());

                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkYwBgh12001(ysxx,tbpcMap,yjzbItemVo.getP1val(),yjzbItemVo.getP2val(),yjBmdMap,score);
            }

        }

        //异地报关指标（海运）
        if((isQyYj(swjgYjDicCodeMap.get(IYjService.YjTypeYdBg)) ||!isClosedYjBreak)){

            ysxx.setYjType(IYjService.YjTypeYdBg);

            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16001.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z16001.getCode(),YjzbCodeEnum.Z16001.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16001.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z16001.getCode());

                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkYdbg16001(ysxx,tbpcMap,yjzbItemVo.getP1val(),yjzbItemVo.getP2val(),yjBmdMap,score);
            }

        }

        //商品单价畸高指标
        if((isQyYj(swjgYjDicCodeMap.get(IYjService.YjTypeJgdj)) ||!isClosedYjBreak)){

            ysxx.setYjType(IYjService.YjTypeJgdj);

            //16101: 单笔报关单明细对应商品单价大于等于10万元
            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16101.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z16101.getCode(),YjzbCodeEnum.Z16101.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16101.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z16101.getCode());
                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkJgdj16101Wm(ysxx,tbpcMap,yjzbItemVo,yjBmdMap,score);
            }

            //16102: 单价>=100元且<10万，近12个月退税>=50万，退税额>=3万，偏差度>=3
            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16102.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z16102.getCode(),YjzbCodeEnum.Z16102.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16102.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z16102.getCode());
                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkJgdj16102Wm(ysxx,tbpcMap,yjzbItemVo.getP1val(),yjzbItemVo.getP2val(),
                        yjzbItemVo.getP3val(),yjzbItemVo.getP4val(),yjBmdMap,score);
            }

            //16103: 单价<100元，近12个月退税>=50万，退税额>=3万，偏差度>=5
            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16103.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z16103.getCode(),YjzbCodeEnum.Z16103.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16103.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z16103.getCode());
                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkJgdj16103Wm(ysxx,tbpcMap,yjzbItemVo.getP1val(),yjzbItemVo.getP2val(),
                        yjzbItemVo.getP3val(),yjzbItemVo.getP4val(),yjBmdMap,score);
            }
        }

        //出口与开票时间间隔指标（外贸专用）
        if((isQyYj(swjgYjDicCodeMap.get(IYjService.YjTypeCkkpSjjg)) ||!isClosedYjBreak)){

            ysxx.setYjType(IYjService.YjTypeCkkpSjjg);

            boolean isExist16201 = false;
            //16201: 关联号对应退税额>=3万 且 开票滞后>=90天
            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16201.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z16201.getCode(),YjzbCodeEnum.Z16201.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16201.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z16201.getCode());
                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                isExist16201 = checkCkkpSjjg16201(ysxx, tbpcMap, yjzbItemVo.getP1val(), yjzbItemVo.getP2val(), yjBmdMap, score);
            }

            //16202: 近12个月16201预警次数汇总提醒
            if((isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16202.getCode())) && isExist16201)
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z16202.getCode(),YjzbCodeEnum.Z16202.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16202.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z16202.getCode());
                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkCkkpSjjg16202(ysxx,tbpcMap,yjzbItemVo.getP1val(),yjBmdMap,score);
            }
        }

        //163、每美元利润率分析指标（外贸专用）
        if((isQyYj(swjgYjDicCodeMap.get(IYjService.YjTypeWmqyMmylrl)) ||!isClosedYjBreak)){

            ysxx.setYjType(IYjService.YjTypeWmqyMmylrl);

            //16301: 近12个月退税额>=P1VAL 且 关联号退税额>=P2VAL 且 每美元利润率<P3VAL
            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16301.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z16301.getCode(),YjzbCodeEnum.Z16301.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16301.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z16301.getCode());
                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkWmqyMmylrl163(ysxx,tbpcMap,yjzbItemVo.getP1val(),yjzbItemVo.getP2val(),
                        yjzbItemVo.getP3val(),yjBmdMap,score);
            }
        }

        //164、风险企业调查评估指标（生产和外贸通用）
        if((isQyYj(swjgYjDicCodeMap.get(IYjService.YjTypeFxqydcpg)) ||!isClosedYjBreak)){

            ysxx.setYjType(IYjService.YjTypeFxqydcpg);

            //16401: 三三智检红码企业预警
            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16401.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z16401.getCode(),YjzbCodeEnum.Z16401.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16401.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z16401.getCode());
                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkFxqydcpg16401(ysxx,tbpcMap,yjBmdMap,score);
            }

            //16402: 日常专项监管疑点企业预警
            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16402.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z16402.getCode(),YjzbCodeEnum.Z16402.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16402.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z16402.getCode());
                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkFxqydcpg16402(ysxx,tbpcMap,yjBmdMap,score);
            }

            //16403: 建议调评数据未做调评处理预警
            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16403.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z16403.getCode(),YjzbCodeEnum.Z16403.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16403.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z16403.getCode());
                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkFxqydcpg16403(ysxx,tbpcMap,yjzbItemVo.getP1val(),yjBmdMap,score);
            }

            //16404: 三新预警单笔涉税金额超阈值预警
            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16404.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z16404.getCode(),YjzbCodeEnum.Z16404.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16404.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z16404.getCode());
                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkFxqydcpg16404(ysxx,tbpcMap,yjzbItemVo.getP1val(),yjBmdMap,score);
            }

            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16406.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z16406.getCode(),YjzbCodeEnum.Z16406.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16406.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z16406.getCode());
                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkFxqydcpg16406(ysxx,tbpcMap,yjBmdMap,score);
            }
        }

        //166、收汇比例偏低指标（生产和外贸通用）
        if((isQyYj(swjgYjDicCodeMap.get(IYjService.YjTypeShblpd)) ||!isClosedYjBreak)){

            ysxx.setYjType(IYjService.YjTypeShblpd);

            //16601: 收汇比例偏低预警
            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16601.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z16601.getCode(),YjzbCodeEnum.Z16601.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z16601.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z16601.getCode());
                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkShblpd16601(ysxx,tbpcMap,yjzbItemVo,yjBmdMap,score);
            }
        }

        //121、未申报物流信息指标（外贸企业适用免退税业务）
        //127、业务员相关预警指标（外贸企业适用免退税业务）
        //两个指标共用同一份取数结果：取数只做一次，121 与 127 复用同一上下文
        boolean needWsbWaxx121 = (isQyYj(swjgYjDicCodeMap.get(IYjService.YjTypeWsbWaxx)) || !isClosedYjBreak);
        boolean needYwy127 = (isQyYj(swjgYjDicCodeMap.get(IYjService.YjTypeYwy)) || !isClosedYjBreak);

        WsbWaxx121Ctx wsbWaxxCtx = null;
        if(needWsbWaxx121 || needYwy127){
            wsbWaxxCtx = buildWsbWaxx121Ctx(ysxx);
        }

        if(needWsbWaxx121){

            ysxx.setYjType(IYjService.YjTypeWsbWaxx);

            logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z12101.getCode(),YjzbCodeEnum.Z12102.getCode());

            checkWsbWaxx12101Wm(ysxx,tbpcMap,yjBmdMap,yjzbItemMap,wsbWaxxCtx);
        }

        if(needYwy127){

            ysxx.setYjType(IYjService.YjTypeYwy);

            logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z12701.getCode(),YjzbCodeEnum.Z12709.getCode());

            checkYwy127xxWm(ysxx,tbpcMap,yjBmdMap,yjzbItemMap,wsbWaxxCtx);
        }

        //123、出口商品码多退税率核对预警（外贸专用）
        if((isQyYj(swjgYjDicCodeMap.get(IYjService.YjTypeYjbmtdtshd)) ||!isClosedYjBreak)){

            ysxx.setYjType(IYjService.YjTypeYjbmtdtshd);

            //12301: 外贸企业退税率就高申报预警
            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z12301.getCode()))
                    ||!isClosedYjBreak){

                logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z12301.getCode(),YjzbCodeEnum.Z12301.getMsg());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z12301.getCode())));

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z12301.getCode());
                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                checkYjbmtdtshd12301(ysxx,tbpcMap,yjzbItemVo.getP1val(),yjBmdMap,score);
            }
        }

        //125、换汇成本超阈值预警（外贸专用）
        if((isQyYj(swjgYjDicCodeMap.get(IYjService.YjTypeHkbccb)) ||!isClosedYjBreak)){

            ysxx.setYjType(IYjService.YjTypeHkbccb);

            logger.info("【执行预警指标：{}-{}】",YjzbCodeEnum.Z12501.getCode(),YjzbCodeEnum.Z12502.getCode());

            //12501: 外贸企业换汇成本超上限预警
            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z12501.getCode()))
                    ||!isClosedYjBreak){

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z12501.getCode());
                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z12501.getCode())));

                checkHkbccb12501(ysxx,tbpcMap,yjzbItemVo,yjBmdMap,score);
            }

            //12502: 外贸企业换汇成本超下限预警
            if(isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z12502.getCode()))
                    ||!isClosedYjBreak){

                YjzbItemVo yjzbItemVo = yjzbItemMap.get(YjzbCodeEnum.Z12502.getCode());
                Integer score=Integer.parseInt(yjzbItemVo.getScore());

                ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z12502.getCode())));

                checkHkbccb12502(ysxx,tbpcMap,yjzbItemVo,yjBmdMap,score);
            }
        }

    }


    private void checkGhqy102All(TaskVo ysxx, Map<String, Long> tbpcMap, Map yjBmdMap, Map<String, YjzbItemVo> yjzbItemMap) {

        YjzbItemVo yjzb10201ItemVo = yjzbItemMap.get(YjzbCodeEnum.Z10201.getCode());
        YjzbItemVo yjzb10204ItemVo = yjzbItemMap.get(YjzbCodeEnum.Z10204.getCode());
        YjzbItemVo yjzb10205ItemVo = yjzbItemMap.get(YjzbCodeEnum.Z10205.getCode());

        boolean isYjZb10201 = (isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z10201.getCode())))||!MyAppConfig.isClosedYjBreak;
        boolean isYjZb10204 = (isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z10204.getCode())))||!MyAppConfig.isClosedYjBreak;
        boolean isYjZb10205 = (isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z10205.getCode())))||!MyAppConfig.isClosedYjBreak;

        if(!isYjZb10204 && !isYjZb10201 && !isYjZb10205){
            super.clearDBType();
            return;
        }

        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setPval1(yjzb10201ItemVo.getP1val());
        pramDTO.setLcslid(ysxx.getLcslid());

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());

        super.changeDataSource(MultipleDataSourceHolder.JSXT);

        List<YjxxNewVo> list =yjMapper.selectGhqy10201(pramDTO);

        List<YjxxNewVo> yjzb10201list=new ArrayList<>();
        List<YjxxNewVo> yjzb10204list=new ArrayList<>();
        List<YjxxNewVo> yjzb10205list=new ArrayList<>();
        for (YjxxNewVo yjxxNewVo : list) {
            boolean isAbQyGllbDm = Arrays.asList("A", "B").contains(yjxxNewVo.getCkqygllbDm());
            if(isYjZb10204 && isAbQyGllbDm && new BigDecimal(yjxxNewVo.getYj_tax()).compareTo(new BigDecimal(yjzb10204ItemVo.getP1val())) > 0){
                yjxxNewVo.setOffset(yjzb10204ItemVo.getP1val());
                yjzb10204list.add(yjxxNewVo);
            }else if (isYjZb10205 && !isAbQyGllbDm && new BigDecimal(yjxxNewVo.getYj_tax()).compareTo(new BigDecimal(yjzb10205ItemVo.getP1val())) > 0){
                yjxxNewVo.setOffset(yjzb10205ItemVo.getP1val());
                yjzb10205list.add(yjxxNewVo);
            }else if(isYjZb10201){
                yjzb10201list.add(yjxxNewVo);
            }
        }

        if((!yjzb10201list.isEmpty() && isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z10201.getCode())))
                ||!MyAppConfig.isClosedYjBreak){
            ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z10201.getCode())));
            Integer score=Integer.parseInt(yjzb10201ItemVo.getScore());
            super.insertYjDataYjxx(yjzb10201list, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z10201.getCode(), score);
        }
        if((!yjzb10204list.isEmpty() && isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z10204.getCode())))
                ||!MyAppConfig.isClosedYjBreak){
            ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z10204.getCode())));
            Integer score=Integer.parseInt(yjzb10204ItemVo.getScore());
            super.insertYjDataYjxx(yjzb10204list, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z10204.getCode(), score);
        }

        if((!yjzb10205list.isEmpty() && isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z10205.getCode())))
                ||!MyAppConfig.isClosedYjBreak){
            ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z10205.getCode())));
            Integer score=Integer.parseInt(yjzb10205ItemVo.getScore());
            super.insertYjDataYjxx(yjzb10205list, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z10205.getCode(), score);
        }
    }

    /**
     * “供货企业正在函调未回函预警”（16406）
     * @param ysxx
     * @param tbpcMap
     * @param yjBmdMap
     * @param score
     */
    private void checkFxqydcpg16406(TaskVo ysxx, Map<String, Long> tbpcMap,Map yjBmdMap, Integer score) {

        super.changeDataSource(MultipleDataSourceHolder.JSXT);
        // 查询供货企业正在函调未回函
        List<YjxxNewVo> list = yjMapper.selectGysHdWhh(ysxx.getLcslid());

        super.insertYjDataYjxx(list, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z16406.getCode(), score);
    }

    /**
     * 121 未申报物流信息 / 127 业务员预警 共用取数
     * 查询免退税申报的报关单信息，并批量预查询出口发票备注、供应商、报关单链路、集装箱、发货模式
     * @param ysxx 任务信息
     * @return 取数上下文，无可用数据时返回null
     */
    private WsbWaxx121Ctx buildWsbWaxx121Ctx(TaskVo ysxx) {

        // 注：SQL 闸与 Java 闸历史上取值不一致，SQL 闸是 2026-04-01、Java 闸是 2026-05-01，实际预警生效口径为 05-01
        String ckrqStart = getYjCkrqStart(IYjService.YjTypeWsbWaxx, YjzbCodeEnum.Z12101.getCode(), IYjService.CkrqStartDefaultJava);
        logger.info("预警指标：121/127，出口日期下限{}", ckrqStart);

        // 1. 查询免退税申报的报关单信息（SQL15）
        super.changeDataSource(MultipleDataSourceHolder.JSXT);
        List<MtsBgxx121Vo> bgdList = yjMapper.selectMtsBgxx121(ysxx.getLcslid(), ckrqStart);

        if(bgdList == null || bgdList.isEmpty()){
            super.clearDBType();
            logger.info("预警指标：121/127，未查询到免退税报关单数据");
            return null;
        }

        // 获取企业登记序号
        String djxh = ysxx.getCpcode();
        if(StringUtils.isEmpty(djxh)){
            super.clearDBType();
            logger.warn("预警指标：121/127，未查询到登记序号：{}", ysxx.getNsrdjno());
            return null;
        }

        WsbWaxx121Ctx ctx = new WsbWaxx121Ctx();
        ctx.setCkrqStart(ckrqStart);
        ctx.setDjxh(djxh);
        ctx.setBgdList(bgdList);

        super.changeDataSource(MultipleDataSourceHolder.SZDP);
        // 4. 批量预查询：所有出口发票备注
        Map<String, FpjcxxbBzVo> fpBzMap = new java.util.HashMap<>();
        // 12701 需要区分「发票不存在」与「发票存在但备注为空」，单独记录存在性，不影响 121 的判定口径
        Map<String, Boolean> fpExistMap = new java.util.HashMap<>();
        for (MtsBgxx121Vo bgd : bgdList) {
            String fphm = bgd.getCkfph();
            if(StringUtils.isNotEmpty(fphm)){

                FpjcxxbBzVo fpjcxxbBzVo = new FpjcxxbBzVo();
                FphmBzVo bzVo = yjMapper.selectFpbzWlxx(fphm);
                String bz = bzVo==null?null:(bzVo.getBz()==null?"":bzVo.getBz());
                fpjcxxbBzVo.setBz(bz);
                fpBzMap.put(fphm, fpjcxxbBzVo);
                fpExistMap.put(fphm, bzVo != null);
            }
        }
        ctx.setFpBzMap(fpBzMap);
        ctx.setFpExistMap(fpExistMap);

        // 5. 批量预查询：所有供应商信息
        Map<String, Map<String, Object>> gysInfoMap = new HashMap<>();
        for (MtsBgxx121Vo bgd : bgdList) {
            String jhpzh = bgd.getJhpzh();
            if(StringUtils.isNotEmpty(jhpzh)){
                Map<String, Object> gysInfo = yjMapper.selectGysxx121(jhpzh);
                if(gysInfo != null){
                    gysInfoMap.put(jhpzh, gysInfo);
                }
            }
        }
        ctx.setGysInfoMap(gysInfoMap);

        super.changeDataSource(MultipleDataSourceHolder.TLTSSH);
        // 2. 批量预查询：报关单链路信息
        List<String> bgdhgbhList = bgdList.stream()
            .map(bgd -> bgd.getBgdhgbh())
            .filter(bgdh -> StringUtils.isNotEmpty(bgdh))
            .collect(java.util.stream.Collectors.toList());
        ctx.setBgdhgbhList(bgdhgbhList);
        Map<String, Map<String, Object>> existBgdwlMap = new java.util.HashMap<>();
        if(!bgdhgbhList.isEmpty()){
            List<Map<String, Object>> existList = yjMapper.selectBgdwlListByBgdhList(djxh, bgdhgbhList);
            for (Map<String, Object> exist : existList) {
                String bgdh = (String) exist.get("BGDHGBH");
                if(StringUtils.isNotEmpty(bgdh)){
                    existBgdwlMap.put(bgdh, exist);
                }
            }
        }
        ctx.setExistBgdwlMap(existBgdwlMap);

        // 6. 批量预查询：所有集装箱信息
        Map<String, Map<String, Object>> jzxhMap = new HashMap<>();
        for (String bgdhgbh : bgdhgbhList) {
            Map<String, Object> jzxx = yjMapper.selectJzxh121(bgdhgbh);
            if(jzxx != null){
                jzxhMap.put(bgdhgbh, jzxx);
            }
        }
        ctx.setJzxhMap(jzxhMap);

        // 7. 批量预查询：所有发货模式
        Map<String, Integer> fhmsMap = new java.util.HashMap<>();
        for (String bgdhgbh : bgdhgbhList) {
            int fhms = yjMapper.selectFhms121(bgdhgbh);
            fhmsMap.put(bgdhgbh, fhms);
        }
        ctx.setFhmsMap(fhmsMap);

        return ctx;
    }

    /**
     * 未申报物流信息预警 - 12101（外贸企业免退税业务）
     * @param ysxx 任务信息
     * @param tbpcMap 同步批次MAP
     * @param yjBmdMap 预警名单MAP
     * @param yjzbItemMap 预警指标配置
     * @param ctx 121/127 共用取数上下文
     */
    private void checkWsbWaxx12101Wm(TaskVo ysxx, Map<String, Long> tbpcMap, Map yjBmdMap, Map<String, YjzbItemVo> yjzbItemMap, WsbWaxx121Ctx ctx) {

        // 取数与批量预取已由 buildWsbWaxx121Ctx 完成，121 与 127 共用同一份结果，此处不再重复查询
        if(ctx == null){
            return;
        }

        String ckrqStart = ctx.getCkrqStart();
        List<MtsBgxx121Vo> bgdList = ctx.getBgdList();
        String djxh = ctx.getDjxh();
        Map<String, FpjcxxbBzVo> fpBzMap = ctx.getFpBzMap();
        Map<String, Map<String, Object>> gysInfoMap = ctx.getGysInfoMap();
        Map<String, Map<String, Object>> existBgdwlMap = ctx.getExistBgdwlMap();
        Map<String, Map<String, Object>> jzxhMap = ctx.getJzxhMap();
        Map<String, Integer> fhmsMap = ctx.getFhmsMap();

        List<YjxxNewVo> yjResult12101List = new ArrayList<>();
        List<YjxxNewVo> yjResult12102List = new ArrayList<>();
        List<Map<String, Object>> insertList = new ArrayList<>();
        List<Map<String, Object>> updateList = new ArrayList<>();

        YjzbItemVo yjzb12101ItemVo = yjzbItemMap.get(YjzbCodeEnum.Z12101.getCode());
        YjzbItemVo yjzb12102ItemVo = yjzbItemMap.get(YjzbCodeEnum.Z12102.getCode());
        // 试点通道放行后，若指标在 YJ_DIC_YJZB 中未配置(sysw<>1)会取不到配置项，此处先行拦截避免后续取值得NPE
        if(yjzb12101ItemVo == null || yjzb12102ItemVo == null){
            logger.warn("预警指标：12101/12102，未在YJ_DIC_YJZB配置或sysw<>'1'，跳过处理");
            return;
        }
        String p1val = yjzb12101ItemVo.getP1val();
        if(StringUtils.isEmpty(p1val)){
            logger.warn("预警指标：12101，未设置预警参数值，跳过处理");
            return;
        }
        BigDecimal threshold = new BigDecimal(p1val);

        Map<String, String> xzqhModelMap = localCache.getCodeNameMap(LocalCache.DM_XZQH, DmXzqhModel::getDm, DmXzqhModel::getQycode);
        Map<String, String> hgcodeModelMap = localCache.getCodeNameMap(LocalCache.DM_HGCODE, HgcodeXzqhModel::getHgcode, HgcodeXzqhModel::getXzqhDm);
        Map<String, String> gbcodeModelMap = localCache.getCodeNameMap(LocalCache.DM_GBCODE, DmGbcodeModel::getGbCode, DmGbcodeModel::getQycode);
        // 8. 遍历报关单，处理物流信息和链路记录
        for (MtsBgxx121Vo bgd : bgdList) {
            String bgdhgbh = bgd.getBgdhgbh();
            if(StringUtils.isEmpty(bgdhgbh)){
                continue;
            }

            String ckfpbz = null;
            // 尝试从出口发票备注提取物流信息
            String fphm = bgd.getCkfph();
            if(StringUtils.isNotEmpty(fphm)){
                FpjcxxbBzVo fpjcxxbBzVo = fpBzMap.get(fphm);
                if(fpjcxxbBzVo.getBz()==null){
                    YjxxNewVo yjxxVo = new YjxxNewVo();
                    yjxxVo.setYj_record(fphm);
                    yjxxVo.setYj_object(bgdhgbh);
                    yjxxVo.setYj_amt(bgd.getMylaj()==null?"0":bgd.getMylaj().toString());
                    yjResult12102List.add(yjxxVo);
                }else {
                    ckfpbz = fpjcxxbBzVo.getBz();
                }
            }

            //出口明细备注
            String ckmxbz = bgd.getBz();
            //申报数据物流信息来源
            String cph = null;
            String yqrq = null;
            String qyd = null;
            String wlxxlyDm = null;
            if (ckfpbz!=null &&
                    (ckfpbz.contains("车牌号") || ckfpbz.contains("起运日") || ckfpbz.contains("起运地") || ckfpbz.contains("快递单号"))) {
                wlxxlyDm = "1"; // 来源：出口发票
            } else if (ckmxbz!=null &&
                    (ckmxbz.contains("车牌号") || ckmxbz.contains("起运日") || ckmxbz.contains("起运地") || ckmxbz.contains("快递单号"))) {
                wlxxlyDm = "2"; // 来源：申报表
            }

            // 根据是否存在记录决定新增还是更新
            String existWlxxly = null;
            Map<String, Object> params=null;
            Map<String, Object> existBgdwl = existBgdwlMap.get(bgdhgbh);
            if(existBgdwl == null){
                // 不存在记录，收集参数待批量插入
                params = buildBgdwlParamsWm(bgd, djxh, cph, yqrq, qyd, wlxxlyDm,
                    ysxx.getSwcode(), gysInfoMap.get(bgd.getJhpzh()), jzxhMap.get(bgdhgbh), fhmsMap.get(bgdhgbh), xzqhModelMap, hgcodeModelMap, gbcodeModelMap);
                params.put("ckfpbz", ckfpbz);
                params.put("ckmxbz", ckmxbz);
                insertList.add(params);
                logger.info("预警指标：12101，收集新增报关单链路信息：BGDHGBH={}", bgdhgbh);
            }else{
                 existWlxxly = (String) existBgdwl.get("WLXXLY_DM");

                if(StringUtils.isEmpty(existWlxxly)){
                    params = new java.util.HashMap<>();
                    params.put("djxh", djxh);
                    params.put("bgdhgbh", bgdhgbh);
                    params.put("wlxxlyDm", wlxxlyDm);
                    params.put("cph", cph);
                    params.put("qyrq", yqrq);
                    params.put("qyd", qyd);
                    params.put("ckfph", fphm);
                    //预警提取数据时保存对应数据来源的完整备注信息
                    params.put("ckfpbz", ckfpbz);
                    params.put("ckmxbz", ckmxbz);
                    params.put("ckrq", Tools.parseString2Date(bgd.getCkrq1(), "yyyy-MM-dd"));
                    params.put("mylaj", bgd.getMylaj());
                    updateList.add(params);
                    logger.info("预警指标：12101，收集更新报关单物流信息：BGDHGBH={}", bgdhgbh);
                }
            }

            // 7.5 决定是否生成预警信息
            if ( StringUtils.isEmpty(existWlxxly) && wlxxlyDm == null && params!=null) {
                processWsbWlxxBgdh(params, yjResult12101List, threshold, ckrqStart);
            }
        }


        // 9. 批量执行插入
        if(!insertList.isEmpty()){
            for (Map<String, Object> params : insertList) {
                yjMapper.insertBgdwl(params);
                // 回写「已存在」标记：127 与 121 共用同一张报关单链路表，
                // 此处不登记会让 127 对刚插入的报关单重复 INSERT，产生重复数据
                String bgdhgbh = (String) params.get("bgdhgbh");
                if(StringUtils.isNotEmpty(bgdhgbh)){
                    Map<String, Object> existEntry = new HashMap<>();
                    existEntry.put("BGDHGBH", bgdhgbh);
                    existBgdwlMap.put(bgdhgbh, existEntry);
                }
            }
            logger.info("预警指标：12101，批量新增报关单链路信息：{}条", insertList.size());
        }

        // 10. 批量执行更新
        if(!updateList.isEmpty()){
            for (Map<String, Object> params : updateList) {
                yjMapper.updateBgdwlWlxx(params);
            }
            logger.info("预警指标：12101，批量更新报关单物流信息：{}条", updateList.size());
        }

        if((!yjResult12101List.isEmpty() && isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z12101.getCode())))
                ||!MyAppConfig.isClosedYjBreak){
            ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z12101.getCode())));
            Integer score=Integer.parseInt(yjzb12101ItemVo.getScore());
            super.insertYjDataYjxx(yjResult12101List, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z12101.getCode(), score);
        }
        if((!yjResult12102List.isEmpty() && isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z12102.getCode())))
                ||!MyAppConfig.isClosedYjBreak){
            ysxx.setYjzbClosedTemp(!isQyYjZb(yjzbItemMap.get(YjzbCodeEnum.Z12101.getCode())));
            Integer score=Integer.parseInt(yjzb12102ItemVo.getScore());
            super.insertYjDataYjxx(yjResult12102List, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z12102.getCode(), score);
        }
    }

    // ==================== 127 业务员预警（外贸企业） ====================

    /**
     * 127 业务员预警（外贸企业）
     *
     * <p>与 121 共用同一份报关单取数上下文（ctx），判定与落库逻辑完全独立，不改动 121 的任何行为：
     * <ul>
     *     <li>采集：直接复用 121 已取到的报关单数据（每个 18 位报关单号一条，取完整报关单号字典序最小的申报明细），
     *         本模块不再单独查询申报明细，出口发票备注与申报明细备注均取自 121 的预取结果；</li>
     *     <li>解析：从出口发票备注（渠道①）、申报明细备注（渠道②）提取「业务员：证件号码」，
     *         一张报关单只解析出一个业务员，不做出口额占比判定；</li>
     *     <li>判定：12701~12709 共 9 个指标，其中 12704 命中时额外生成一条业务员待备任务记录；</li>
     *     <li>落库：报关单链路表的业务员列由本模块独占维护，物流列仍由 121 独占维护，两个模块互不覆盖。</li>
     * </ul>
     *
     * @param ysxx 任务信息
     * @param tbpcMap 同步批次MAP
     * @param yjBmdMap 预警名单MAP
     * @param yjzbItemMap 预警指标配置
     * @param ctx 121/127 共用取数上下文
     */
    private void checkYwy127xxWm(TaskVo ysxx, Map<String, Long> tbpcMap, Map yjBmdMap,
                                 Map<String, YjzbItemVo> yjzbItemMap, WsbWaxx121Ctx ctx) {

        if(ctx == null){
            return;
        }

        String djxh = ctx.getDjxh();

        // 1. 报关单级基准数据：直接复用 121 已取到的报关单（每个 18 位报关单号一条），
        //    监管方式 9710/9810 的跨境电商业务不采集
        Map<String, MtsBgxx121Vo> bgdMap = new LinkedHashMap<>();
        for (MtsBgxx121Vo bgd : ctx.getBgdList()) {
            String bgdhgbh = bgd.getBgdhgbh();
            if(StringUtils.isEmpty(bgdhgbh) || isExcludeJgfs127(bgd.getJgfsDm())){
                continue;
            }
            // 121/127 共用取数，SQL 取数闸按 121 的 ckrqStart 放行；127 出口日期口径独立，
            // 此处做内存二次过滤，剔除早于 CKRQ_START_127 的报关单（yyyy-MM-dd 字典序即时间序）
            String ckrq1 = bgd.getCkrq1();
            if(StringUtils.isEmpty(ckrq1) || ckrq1.compareTo(CKRQ_START_127) < 0){
                continue;
            }
            bgdMap.put(bgdhgbh, bgd);
        }
        if(bgdMap.isEmpty()){
            logger.info("预警指标：127，无可采集的报关单数据（9710/9810业务已排除）");
            return;
        }

        // 2. 逐张报关单解析业务员：备注取自 121 已预取的出口发票备注与申报明细备注，
        //    本模块不再单独查询申报明细
        List<Ywy127BgdVo> bgdResultList = new ArrayList<>();
        Set<String> zjhmSet = new LinkedHashSet<>();
        for (MtsBgxx121Vo bgd : bgdMap.values()) {
            Ywy127BgdVo res = parseYwy127Bgd(bgd, ctx);
            if(res == null){
                continue;
            }
            bgdResultList.add(res);
            if(res.getYwList() != null){
                for (Ywy127YwVo yw : res.getYwList()) {
                    if(yw.isValid() && StringUtils.isNotEmpty(yw.getZjhm())){
                        zjhmSet.add(yw.getZjhm());
                    }
                }
            }
        }
        if(bgdResultList.isEmpty()){
            logger.info("预警指标：127，无可解析的报关单数据");
            return;
        }

        // 3. 批量查询业务员备案域数据（TLTSSH：备案表、风险名库、档案库与链路表同库）
        super.changeDataSource(MultipleDataSourceHolder.TLTSSH);
        Map<String, YwyBaVo> baMap = new HashMap<>();
        Map<String, YwyFxmkVo> fxmkMap = new HashMap<>();
        Map<String, YwyDaVo> daMap = new HashMap<>();
        List<String> zjhmList = new ArrayList<>(zjhmSet);
        // Oracle IN 列表长度上限 1000，按 500 一批查询
        for (int i = 0; i < zjhmList.size(); i += 500) {
            List<String> batch = zjhmList.subList(i, Math.min(i + 500, zjhmList.size()));
            for (YwyBaVo ba : yjMapper.selectYwyBaListByZjhmList(new BigDecimal(djxh), batch)) {
                if (ba != null && StringUtils.isNotEmpty(ba.getZjhm())) {
                    baMap.put(ba.getZjhm(), ba);
                }
            }
            for (YwyFxmkVo fx : yjMapper.selectYwyFxmkListByZjhmList(batch)) {
                if (fx != null && StringUtils.isNotEmpty(fx.getZjhm())) {
                    fxmkMap.put(fx.getZjhm(), fx);
                }
            }
            for (YwyDaVo da : yjMapper.selectYwyDaListByZjhmList(batch)) {
                if (da != null && StringUtils.isNotEmpty(da.getZjhm())) {
                    daMap.put(da.getZjhm(), da);
                }
            }
        }

        // 4. 回填备案信息中的业务员姓名（已备案的以备案信息为准）
        for (Ywy127BgdVo res : bgdResultList) {
            if(res.getYwList() == null){
                continue;
            }
            for (Ywy127YwVo yw : res.getYwList()) {
                YwyBaVo ba = baMap.get(yw.getZjhm());
                if(ba != null && StringUtils.isNotBlank(ba.getYwyxm())){
                    yw.setYwyxm(ba.getYwyxm());
                }
            }
            // 一张报关单只解析出一个业务员，无需再按出口额占比选主要业务员
            Ywy127YwVo main = res.getYwList().isEmpty() ? null : res.getYwList().get(0);
            if(main != null){
                res.setYwzjhm(main.getZjhm());
                res.setYwcjlyDm(main.getChannel());
            }
        }

        // 5. 指标参数
        int taskLimitDays = getYwyP1valAsInt(yjzbItemMap, YjzbCodeEnum.Z12704.getCode(), 15);

        List<YjxxNewVo> yj12701List = new ArrayList<>();
        List<YjxxNewVo> yj12702List = new ArrayList<>();
        List<YjxxNewVo> yj12703List = new ArrayList<>();
        List<YjxxNewVo> yj12704List = new ArrayList<>();
        List<YjxxNewVo> yj12705List = new ArrayList<>();
        List<YjxxNewVo> yj12706List = new ArrayList<>();
        List<YjxxNewVo> yj12707List = new ArrayList<>();
        List<YjxxNewVo> yj12708List = new ArrayList<>();
        List<YjxxNewVo> yj12709List = new ArrayList<>();

        // 证件号 -> 已关联报关单数（12706 判定「首次申报」），0 表示尚无历史关联
        Map<String, Integer> ywDeclareCountMap = new HashMap<>();
        // 证件号 -> 本批次已生成过待备任务，避免同一业务员出现在多张报关单时重复 INSERT 触发 UK(DJXH,ZJHM) 冲突
        Set<String> ywyTaskCreatedSet = new HashSet<>();

        // 6. 逐单判定并落库
        Map<String, Map<String, Object>> existBgdwlMap = ctx.getExistBgdwlMap();
        for (Ywy127BgdVo res : bgdResultList) {
            String bgdhgbh = res.getBgdhgbh();
            MtsBgxx121Vo bgd = bgdMap.get(bgdhgbh);
            String mylaj = bgd.getMylaj() == null ? "0" : bgd.getMylaj().toString();

            // 12701 出口发票号码不存在：与 12102 同口径，发票号非空但数电发票库中查不到
            if(res.getNotExistFpjhList() != null && !res.getNotExistFpjhList().isEmpty()){
                String notExistFpjh = res.getNotExistFpjhList().get(0);
                YjxxNewVo vo = new YjxxNewVo();
                vo.setYj_object(bgdhgbh);
                vo.setYj_record(notExistFpjh);
                vo.setKprq(res.getCkrq());
                vo.setYj_amt(mylaj);
                vo.setYjMsg("报关单（" + bgdhgbh + "）出口日期（" + res.getCkrq() + "），企业填报的出口发票号码（"
                        + notExistFpjh + "）不存在，请注意审核！");
                yj12701List.add(vo);
            }

            // 12702 未按规范填写业务员信息：备注无「业务员」关键字，或有「业务员：」但后面为空
            if(!res.isHasTag() || res.isEmptyValueTag()){
                YjxxNewVo vo = new YjxxNewVo();
                vo.setYj_object(bgdhgbh);
                vo.setKprq(res.getCkrq());
                vo.setYj_amt(mylaj);
                vo.setYjMsg("报关单（" + bgdhgbh + "）出口日期（" + res.getCkrq()
                        + "）未按规范填写业务员信息，请注意审核！");
                yj12702List.add(vo);
            }

            // 12703 业务员证件号码格式不正确
            if(StringUtils.isNotEmpty(res.getInvalidZjhm())){
                YjxxNewVo vo = new YjxxNewVo();
                vo.setYj_object(bgdhgbh);
                vo.setKprq(res.getCkrq());
                vo.setYj_amt(mylaj);
                vo.setYjMsg("报关单（" + bgdhgbh + "）出口日期（" + res.getCkrq() + "）业务员证件号码（"
                        + res.getInvalidZjhm() + "）格式不正确，请注意审核！");
                yj12703List.add(vo);
            }

            // 业务员级判定
            if(res.getYwList() != null){
                for (Ywy127YwVo yw : res.getYwList()) {
                    String zjhm = yw.getZjhm();
                    YwyBaVo ba = baMap.get(zjhm);
                    boolean baed = ba != null && "2".equals(ba.getBazt());
                    Date ckrq = Tools.parseString2Date(res.getCkrq(), "yyyy-MM-dd");

                    // 12704 业务员未备案
                    if(!baed){
                        YjxxNewVo vo = new YjxxNewVo();
                        vo.setYj_object(bgdhgbh);
                        vo.setYj_record(zjhm);
                        vo.setKprq(res.getCkrq());
                        vo.setYj_amt(mylaj);
                        vo.setYjMsg("报关单（" + bgdhgbh + "）出口日期（" + res.getCkrq() + "）业务员（"
                                + "证件号码 " + zjhm + "）尚未完成备案。");
                        yj12704List.add(vo);

                        // 额外落一条待备任务记录（同一证件号在本批次只处理一次）
                        if(ywyTaskCreatedSet.add(zjhm)){
                            createYwyBaTask(ysxx, djxh, yw, ba, taskLimitDays);
                        }
                    } else {
                        String ywName = getYwyNameShow(yw.getYwyxm());
                        // 12706 新增业务员首次申报退税
                        // 前提：已备案。未备案的业务员姓名为空，不出本指标，只由 12704 覆盖。
                        // 判定：本企业该证件号码尚无历史关联的报关单链路记录，即首次办理出口退（免）税申报。
                        Integer cnt = ywDeclareCountMap.get(zjhm);
                        if(cnt == null){
                            Integer c = yjMapper.selectYwyBgdwlCountByZjhm(djxh, zjhm);
                            cnt = c == null ? 0 : c;
                            ywDeclareCountMap.put(zjhm, cnt);
                        }
                        if(cnt == 0){
                            // 档案库首次备案时间仅用于提示语展示，无档案记录时省略该片段
                            YwyDaVo da = daMap.get(zjhm);
                            Date sfbasj = da == null ? null : da.getSfbasj();
                            String baDatePart = (sfbasj == null) ? "" : "于（" + Tools.format(sfbasj, "yyyy-MM-dd") + "）完成备案，";
                            YjxxNewVo vo = new YjxxNewVo();
                            vo.setYj_object(bgdhgbh);
                            vo.setYj_record(zjhm);
                            vo.setKprq(res.getCkrq());
                            vo.setYj_amt(mylaj);
                            vo.setYjMsg("报关单（" + bgdhgbh + "）出口日期（" + res.getCkrq()
                                    + "），业务员（" + ywName + "，证件号码 " + zjhm + "）" + baDatePart
                                    + "本次为该业务员首次申报退税，请注意审核！");
                            yj12706List.add(vo);
                        }

                        // 12708 离职后发生出口业务
                        if("3".equals(ba.getYwyzt()) && ba.getGzrqjz() != null && ckrq != null
                                && ba.getGzrqjz().before(ckrq)){
                            YjxxNewVo vo = new YjxxNewVo();
                            vo.setYj_object(bgdhgbh);
                            vo.setYj_record(zjhm);
                            vo.setKprq(res.getCkrq());
                            vo.setYj_amt(mylaj);
                            vo.setYjMsg("报关单（" + bgdhgbh + "）出口日期（" + res.getCkrq() + "），业务员（"
                                    + ywName + "，证件号码 " + zjhm + "）已于（"
                                    + Tools.format(ba.getGzrqjz(), "yyyy-MM-dd") + "）离职，之后仍发生出口业务，请加强审核！");
                            yj12708List.add(vo);
                        }

                        // 12709 入职前发生出口业务
                        if(ba.getGzrqks() != null && ckrq != null && ba.getGzrqks().after(ckrq)){
                            YjxxNewVo vo = new YjxxNewVo();
                            vo.setYj_object(bgdhgbh);
                            vo.setYj_record(zjhm);
                            vo.setKprq(res.getCkrq());
                            vo.setYj_amt(mylaj);
                            vo.setYjMsg("报关单（" + bgdhgbh + "）出口日期（" + res.getCkrq() + "），业务员（"
                                    + ywName + "，证件号码 " + zjhm + "）入职日期为（"
                                    + Tools.format(ba.getGzrqks(), "yyyy-MM-dd") + "），此前已发生出口业务，请加强审核！");
                            yj12709List.add(vo);
                        }
                    }

                    // 12707 风险业务员
                    YwyFxmkVo fx = fxmkMap.get(zjhm);
                    if(fx != null){
                        YjxxNewVo vo = new YjxxNewVo();
                        vo.setYj_object(bgdhgbh);
                        vo.setYj_record(zjhm);
                        vo.setKprq(res.getCkrq());
                        vo.setYj_amt(mylaj);
                        vo.setYjMsg("报关单（" + bgdhgbh + "）出口日期（" + res.getCkrq() + "），业务员（"
                                + "证件号码 " + zjhm + "）命中业务员风险名库，风险类型（"
                                + getYwyFxlxName(fx.getFxlx()) + "），风险情况（"
                                + (StringUtils.isBlank(fx.getFxms()) ? "—" : fx.getFxms()) + "），请加强审核！");
                        yj12707List.add(vo);
                    }
                }
            }

            // 7. 落库：报关单链路表的业务员列
            Map<String, Object> params = new HashMap<>();
            params.put("djxh", djxh);
            params.put("bgdhgbh", bgdhgbh);
            params.put("ywzjhm", res.getYwzjhm());
            params.put("ywcjlyDm", res.getYwcjlyDm());
            params.put("ckfpbz", res.getFpBz());
            params.put("ckmxbz", res.getCkmxbz());
            Map<String, Object> exist = existBgdwlMap == null ? null : existBgdwlMap.get(bgdhgbh);
            if(exist == null){
                params.put("tmsjsffDm", bgd.getTmsjsffDm() == null ? "2" : bgd.getTmsjsffDm());
                params.put("mylaj", bgd.getMylaj());
                params.put("spdlDm", bgd.getSpdlDm());
                params.put("ckrq", Tools.parseString2Date(res.getCkrq(), "yyyy-MM-dd"));
                params.put("tydh", bgd.getTydh());
                params.put("jhpzh", bgd.getJhpzh());
                params.put("ghfnsrsbh", bgd.getGhfnsrsbh1());
                params.put("ckfph", bgd.getCkfph());

                params.put("ysfsDm", bgd.getYsfsDm());
                params.put("hzdwdqDm", bgd.getHzdwdqDm());
                params.put("hggqkaDm", bgd.getHggqkaDm());
                params.put("zzmdgdqszDm", bgd.getZzmdgdqszDm());

                yjMapper.insertBgdwlYwy(params);
                logger.info("预警指标：127，新增报关单链路业务员信息：BGDHGBH={}，YWZJHM={}", bgdhgbh, res.getYwzjhm());
            } else {
                String ywcjlyDm = (String)exist.get("YWCJLY_DM");
                if(StringUtils.isEmpty(ywcjlyDm)){
                    yjMapper.updateBgdwlYwy(params);
                    logger.info("预警指标：127，更新报关单链路业务员信息：BGDHGBH={}，YWZJHM={}", bgdhgbh, res.getYwzjhm());
                }
            }
        }

        // 8. 12705 待完善业务员备案任务超期未完成（企业级，不限本次采集范围）
        for (YwyBaVo ba : yjMapper.selectYwyBaOverdueList(new BigDecimal(djxh))) {
            if(ba == null || StringUtils.isEmpty(ba.getZjhm())){
                continue;
            }
            YjxxNewVo vo = new YjxxNewVo();
            vo.setYj_record(ba.getZjhm());
            vo.setYjMsg("业务员（"  + "证件号码 " + ba.getZjhm() + "）待完善备案任务已超期未完成（截止日期 "
                    + Tools.format(ba.getRwjzsj(), "yyyy-MM-dd") + "）。");
            yj12705List.add(vo);
        }

        // 9. 预警落库
        ysxx.setYjType(IYjService.YjTypeYwy);
        insertYwy127Yjxx(yj12701List, ysxx, tbpcMap, yjBmdMap, yjzbItemMap, YjzbCodeEnum.Z12701.getCode());
        insertYwy127Yjxx(yj12702List, ysxx, tbpcMap, yjBmdMap, yjzbItemMap, YjzbCodeEnum.Z12702.getCode());
        insertYwy127Yjxx(yj12703List, ysxx, tbpcMap, yjBmdMap, yjzbItemMap, YjzbCodeEnum.Z12703.getCode());
        insertYwy127Yjxx(yj12704List, ysxx, tbpcMap, yjBmdMap, yjzbItemMap, YjzbCodeEnum.Z12704.getCode());
        insertYwy127Yjxx(yj12705List, ysxx, tbpcMap, yjBmdMap, yjzbItemMap, YjzbCodeEnum.Z12705.getCode());
        insertYwy127Yjxx(yj12706List, ysxx, tbpcMap, yjBmdMap, yjzbItemMap, YjzbCodeEnum.Z12706.getCode());
        insertYwy127Yjxx(yj12707List, ysxx, tbpcMap, yjBmdMap, yjzbItemMap, YjzbCodeEnum.Z12707.getCode());
        insertYwy127Yjxx(yj12708List, ysxx, tbpcMap, yjBmdMap, yjzbItemMap, YjzbCodeEnum.Z12708.getCode());
        insertYwy127Yjxx(yj12709List, ysxx, tbpcMap, yjBmdMap, yjzbItemMap, YjzbCodeEnum.Z12709.getCode());
    }

    /**
     * 解析单张报关单的业务员信息
     *
     * <p>口径：
     * <ul>
     *     <li>备注来源与 121 一致：出口发票备注（渠道①）、申报明细备注（渠道②），两者均取自 121 已取到的数据；</li>
     *     <li>渠道①命中「业务员」关键字则不再看渠道②；</li>
     *     <li>一张报关单只解析出一个业务员，不做出口额占比判定。</li>
     * </ul>
     *
     * @param bgd 报关单级数据（121 取数结果，含该报关单第一条明细的备注与出口发票号）
     * @param ctx 取数上下文
     * @return 报关单级业务员采集结果
     */
    private Ywy127BgdVo parseYwy127Bgd(MtsBgxx121Vo bgd, WsbWaxx121Ctx ctx) {

        if(bgd == null){
            return null;
        }

        Ywy127BgdVo res = new Ywy127BgdVo();
        res.setBgdhgbh(bgd.getBgdhgbh());
        res.setCkrq(bgd.getCkrq1());
        res.setFpjh(bgd.getCkfph());
        res.setCkmxbz(bgd.getBz());

        Map<String, FpjcxxbBzVo> fpBzMap = ctx.getFpBzMap();
        Map<String, Boolean> fpExistMap = ctx.getFpExistMap();

        String fphm = bgd.getCkfph();

        // 12701：数电发票库中不存在的出口发票号
        List<String> notExistFpjhList = new ArrayList<>();
        if(StringUtils.isNotEmpty(fphm) && fpExistMap != null){
            Boolean exist = fpExistMap.get(fphm);
            if(exist != null && !exist){
                notExistFpjhList.add(fphm);
            }
        }
        res.setNotExistFpjhList(notExistFpjhList);

        // 渠道一、 出口发票备注优先，命中后不再看渠道②
        YwyParseVo parse = null;
        String channel = null;
        String fpBz = null;
        if(StringUtils.isNotEmpty(fphm) && fpBzMap != null){
            FpjcxxbBzVo fpjcxxbBzVo = fpBzMap.get(fphm);
            fpBz = fpjcxxbBzVo == null ? null : fpjcxxbBzVo.getBz();
        }
        res.setFpBz(fpBz);
        if(StringUtils.isNotEmpty(fpBz)){
            YwyParseVo fpParse = parseYwyBz(fpBz);
            if(fpParse.isHasTag()){
                parse = fpParse;
                channel = "1";
            }
        }
        // 渠道二、 申报明细备注
        if(parse == null && StringUtils.isNotEmpty(bgd.getBz())){
            YwyParseVo mxParse = parseYwyBz(bgd.getBz());
            if(mxParse.isHasTag()){
                parse = mxParse;
                channel = "2";
            }
        }

        List<Ywy127YwVo> ywList = new ArrayList<>();
        res.setYwList(ywList);

        // 该报关单没有任何业务员信息 -> 计入 12702
        if(parse == null){
            return res;
        }

        res.setHasTag(true);

        // 「业务员」之后无实质内容（缺内容或仅有冒号等分隔符）-> 计入 12702 未按规范填写
        if(StringUtils.isBlank(parse.getTagValue())){
            res.setEmptyValueTag(true);
            return res;
        }

        String zjhm = parse.getZjhm();
        // 有内容但校验不出合法证件号码 -> 计入 12703 证件号码格式不正确
        if(StringUtils.isEmpty(zjhm)){
            res.setInvalidZjhm(pickInvalidYwyZjhm(parse.getTagValue()));
            return res;
        }

        Ywy127YwVo yw = new Ywy127YwVo();
        yw.setZjhm(zjhm);
        // 备注中不含业务员姓名，姓名只能由备案信息回填
        yw.setZjlx(parse.getZjlx());
        yw.setChannel(channel);
        yw.setValid(true);
        ywList.add(yw);

        return res;
    }

    /**
     * 解析备注中的「业务员」信息
     *
     * <p>口径：
     * <ul>
     *     <li>企业填报的备注中一定含「业务员」三个字，按这三个字做匹配；</li>
     *     <li>匹配不到 -> 未按规范填写业务员信息（12702）；</li>
     *     <li>匹配到则取其后内容，做全角转半角、大写归一（保留分隔符）；剔除分隔符后第一位须为数字或字母，
     *         若以中文等开头则视同为空（12702）；</li>
     *     <li>以数字/字母开头时锚定取首段连续字母数字串判定证件号：校验通过 -> 正常采集（身份证/护照/其他均可）；
     *         开头合法但号码本身格式不对 -> 证件号码格式不正确（12703）；</li>
     *     <li>备注中不含业务员姓名，因此只解析证件号码，不解析姓名。</li>
     * </ul>
     */
    private YwyParseVo parseYwyBz(String bz) {
        YwyParseVo vo = new YwyParseVo();
        if(StringUtils.isBlank(bz)){
            return vo;
        }
        String text = bz.trim();
        int idx = text.indexOf(YWY_BIZMANAGER_TAG);
        if(idx < 0){
            // 匹配不到「业务员」三个字 -> 未按规范填写
            return vo;
        }
        vo.setHasTag(true);
        String rest = text.substring(idx + YWY_BIZMANAGER_TAG.length());
        // 清洗：全角转半角、大写归一（保留冒号/逗号/空白等分隔符，用于后续切段）
        String cleaned = cleanYwyZjhmText(rest);
        // 「业务员」之后无实质内容（去掉冒号、逗号、空白等分隔符后为空，如仅有冒号），按未规范填写处理（12702）
        if(cleaned == null || YWY_BZ_SPLIT_PATTERN.matcher(cleaned).replaceAll("").isEmpty()){
            vo.setTagValue(null);
            return vo;
        }
        // 剔除分隔符后第一位必须是数字或字母，否则（如直接是中文）视同「业务员：」后面为空，同样归入 12702
        char firstChar = YWY_BZ_SPLIT_PATTERN.matcher(cleaned).replaceAll("").charAt(0);
        if(!((firstChar >= '0' && firstChar <= '9') || (firstChar >= 'A' && firstChar <= 'Z'))){
            vo.setTagValue(null);
            return vo;
        }
        vo.setTagValue(cleaned);
        String zjhm = extractYwyZjhm(cleaned);
        if(zjhm != null){
            vo.setZjhm(zjhm);
            vo.setZjlx(inferZjlxByZjhm(zjhm));
        }
        // 未找到合法身份证号，证件号留空，由调用方归入 12703
        return vo;
    }

    /**
     * 备注文本归一：全角转半角、转大写（保留空格与分隔符，作为证件号切分边界）
     */
    private String normalizeYwyZjhm(String s) {
        if(StringUtils.isBlank(s)){
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if(c == '\u3000'){
                // 全角空格转半角空格（作为分隔符保留，不删除）
                sb.append(' ');
                continue;
            }
            if(c >= '\uFF01' && c <= '\uFF5E'){
                // 全角转半角
                sb.append((char)(c - '\uFF01' + '!'));
            } else {
                sb.append(c);
            }
        }
        return sb.toString().toUpperCase();
    }

    /**
     * 备注文本清洗：仅做全角转半角、大写归一，保留冒号、逗号、顿号、分号、空白等分隔符
     *
     * <p>证件号与尾随备注内容（如「成交方式：FOB」）靠这些分隔符区分，
     * 故不能提前删除，否则会与证件号粘连导致误截。
     */
    private String cleanYwyZjhmText(String text) {
        return normalizeYwyZjhm(text);
    }

    /**
     * 从清洗后的备注文本中提取证件号码
     *
     * <p>严格规则：证件号必须紧跟「业务员」之后（去掉前导分隔符后第一位即为数字或字母，不能是中文），
     * 且只能是“恰好 18 位身份证”或“一段连续的数字+英文字母”。
     * <ol>
     *     <li>去掉前导分隔符后，用 [0-9A-Z]+ 锚定截取开头的第一段连续字母数字串（遇中文/分隔符即截断）；
     *         若开头即为中文等非字母数字字符，则认定不存在证件号，直接返回 null。</li>
     *     <li>整段连续串若恰好为 18 位身份证形状则严格校验校验位；否则整串按“数字+字母”证件号宽松判定
     *         （含数字、长度 8~20）——不允许从更长的连续串中先截 18 位当作身份证。</li>
     * </ol>
     * 找不到合法号码时返回 null（由调用方归入 12703）。
     */
    private String extractYwyZjhm(String text) {
        if(StringUtils.isBlank(text)){
            return null;
        }
        // 「业务员」之后（去掉前导分隔符）第一位不能是中文：必须是恰好 18 位身份证，或一段连续的数字+字母。
        // 锚定起始处取首段连续字母数字串（[0-9A-Z]+，遇非字母/数字即截断），
        // 绝不从更长的连续串中先截 18 位当身份证，也不跳过开头的中文去捞后面备注里的字母数字。
        String lead = YWY_BZ_SPLIT_PATTERN.matcher(text).replaceAll(" ").trim();
        Matcher alnum = YWY_ALNUM_PATTERN.matcher(lead);
        if(alnum.lookingAt()){
            String run = alnum.group();
            if(isValidYwyZjhmToken(run)){
                return run;
            }
        }
        return null;
    }

    /**
     * 判断切段后的 token 是否为合法证件号码（身份证严格、其它宽松）
     *
     * <ul>
     *     <li>仅由 [0-9A-Z] 组成且至少含一个数字；</li>
     *     <li>18 位身份证形状（前 17 位数字、末位数字或 X）：必须通过校验位验证，否则视为格式不正确；</li>
     *     <li>其它类型（护照、港澳台居民证、军官证等）：长度落在 [{@link #YWY_VALID_ZJHM_MIN_LEN}, {@link #YWY_ZJHM_MAX_LEN}] 区间即接受。</li>
     * </ul>
     */
    private boolean isValidYwyZjhmToken(String token) {
        if(StringUtils.isBlank(token)){
            return false;
        }
        boolean hasDigit = false;
        for (int i = 0; i < token.length(); i++) {
            char c = token.charAt(i);
            boolean digit = c >= '0' && c <= '9';
            boolean alpha = c >= 'A' && c <= 'Z';
            if(!digit && !alpha){
                return false;
            }
            if(digit){
                hasDigit = true;
            }
        }
        if(!hasDigit){
            return false;
        }
        if(YWY_ZJHM_PATTERN.matcher(token).matches()){
            // 身份证形状：严格校验位
            return isValidYwyZjhm(token);
        }
        // 其它证件：宽松长度区间
        return token.length() >= YWY_VALID_ZJHM_MIN_LEN && token.length() <= YWY_ZJHM_MAX_LEN;
    }

    /**
     * 提取 12703 展示用的证件号原文
     *
     * <p>与提取口径一致：仅在去掉前导分隔符后开头即为字母数字时，取首段连续串展示；
     * 不再从中文后面或长数字串中间硬截 18 位。若开头即为中文，则按上限截断展示折叠后的原文。
     */
    private String pickInvalidYwyZjhm(String cleaned) {
        if(StringUtils.isBlank(cleaned)){
            return null;
        }
        // 分隔符折叠为单个空格并去首尾，保证展示可读
        String show = YWY_BZ_SPLIT_PATTERN.matcher(cleaned).replaceAll(" ").trim();
        Matcher alnum = YWY_ALNUM_PATTERN.matcher(show);
        // 开头即为字母数字时，取首段连续串作为无效证件号候选（不截断为 18 位）
        if(alnum.lookingAt()){
            show = alnum.group();
        }
        return show.length() > YWY_INVALID_ZJHM_MAX_LEN
                ? show.substring(0, YWY_INVALID_ZJHM_MAX_LEN) : show;
    }

    /**
     * 业务员姓名展示：为空统一显示「—」（与企业端、税务端列表口径一致）
     */
    private String getYwyNameShow(String ywyxm) {
        return StringUtils.isNotBlank(ywyxm) ? ywyxm : YWY_NAME_EMPTY_SHOW;
    }

    /**
     * 证件类型按证件号码规则推断：18 位身份证（校验位通过）为 1，护照形状为 2，其余为 3（其他）
     */
    private String inferZjlxByZjhm(String zjhm) {
        if(zjhm == null){
            return "3";
        }
        if(YWY_ZJHM_PATTERN.matcher(zjhm).matches() && isValidYwyZjhm(zjhm)){
            return "1";
        }
        if(YWY_PASSPORT_PATTERN.matcher(zjhm).matches()){
            return "2";
        }
        return "3";
    }

    /**
     * 校验身份证号码格式：18位，前17位为数字，末位为数字或X，且校验位正确
     */
    private boolean isValidYwyZjhm(String zjhm) {
        if(zjhm == null || zjhm.length() != 18){
            return false;
        }
        for (int i = 0; i < 17; i++) {
            if(!Character.isDigit(zjhm.charAt(i))){
                return false;
            }
        }
        char last = zjhm.charAt(17);
        if(last != 'X' && !Character.isDigit(last)){
            return false;
        }
        int[] weight = {7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2};
        char[] checkCode = {'1', '0', 'X', '9', '8', '7', '6', '5', '4', '3', '2'};
        int sum = 0;
        for (int i = 0; i < 17; i++) {
            sum += (zjhm.charAt(i) - '0') * weight[i];
        }
        return checkCode[sum % 11] == last;
    }

    /**
     * 判断监管方式是否属于 9710/9810（跨境电商业务不采集）
     */
    private boolean isExcludeJgfs127(String jgfsDm) {
        if(StringUtils.isBlank(jgfsDm)){
            return false;
        }
        return "9710".equals(jgfsDm.trim()) || "9810".equals(jgfsDm.trim());
    }

    /**
     * 取指标参数 P1VAL 为整数，异常时返回默认值
     */
    private int getYwyP1valAsInt(Map<String, YjzbItemVo> yjzbItemMap, String zbcode, int defaultVal) {
        YjzbItemVo vo = yjzbItemMap.get(zbcode);
        if(vo == null || StringUtils.isBlank(vo.getP1val())){
            return defaultVal;
        }
        try {
            return Integer.parseInt(vo.getP1val().trim());
        } catch (Exception e) {
            logger.warn("预警指标：{}，参数值配置异常：{}", zbcode, vo.getP1val());
            return defaultVal;
        }
    }

    /**
     * 风险类型代码转中文名称
     */
    private String getYwyFxlxName(String fxlx) {
        if(StringUtils.isBlank(fxlx)){
            return "—";
        }
        if("1".equals(fxlx.trim())){
            return "骗税";
        }
        if("2".equals(fxlx.trim())){
            return "违规退税";
        }
        if("3".equals(fxlx.trim())){
            return "出口风险商品";
        }
        if("4".equals(fxlx.trim())){
            return "其他";
        }
        return fxlx;
    }

    /**
     * 12704 命中时生成（或刷新）业务员待备任务记录
     *
     * <p>口径（对应需求 4.5.3（二）待完善业务员备案任务生成规则补充说明）：
     * <ul>
     *     <li>备案表中无该证件号记录（从未保存过）-> 新增一条记录直接进入「待备任务」场景，
     *         创建渠道固定为税务端；采集只能从备注中解析出证件号码，
     *         因此姓名、手机号码、工作日期、主要出口产品、雇佣与来源等要素一律为空，
     *         证件类型按证件号码规则推断；</li>
     *     <li>存在记录且 BAZT=0（仅保存、未提交，创建渠道为企业端）-> 创建渠道改写为税务端，
     *         记录随即从企业端「未备案」场景转入「待备任务」场景，已录入的备案要素原样保留，
     *         企业在此基础上继续完善并提交备案；</li>
     *     <li>待备任务期限沿用首次生成时的截止日期、不重新计时：已有截止时间的记录只刷新创建渠道，
     *         不重写截止时间与提示文案（提交后被回退重新回到待备任务时同样适用）；</li>
     *     <li>存在记录且 BAZT=1（待确认）-> 不动，企业端已提交备案、等待税务确认，
     *         重复生成待备任务会干扰既有办理流程；</li>
     *     <li>不写 BASJ（最近一次提交备案时间），否则会把「尚未正式备案」的业务员
     *         误计入档案库「首次备案时间 SFBASJ = MIN(BASJ)」，导致 12706 提示语展示的备案日期失真。</li>
     * </ul>
     */
    private void createYwyBaTask(TaskVo ysxx, String djxh, Ywy127YwVo yw, YwyBaVo ba, int limitDays) {
        String nsrsbh = ysxx.getNsrdjno();
        if(StringUtils.isBlank(nsrsbh)){
            logger.warn("预警指标：12704，纳税人识别号为空，跳过生成待备任务，证件号码：{}", yw.getZjhm());
            return;
        }
        // 采集只能从备注中解析出证件号码，姓名等要素均为空；姓名仅在已有备案信息时回填
        String ywyxm = StringUtils.isNotBlank(yw.getYwyxm()) ? yw.getYwyxm() : null;
        // 证件类型按证件号码规则推断
        String zjlx = inferZjlxByZjhm(yw.getZjhm());

        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, limitDays);
        Date rwjzsj = cal.getTime();

        if(ba == null){
            // 从未保存过 -> 直接新建记录进入「待备任务」场景
            Map<String, Object> params = new HashMap<>();
            params.put("djxh", djxh);
            params.put("nsrsbh", nsrsbh);
            params.put("qymc", ysxx.getNsrmc());
            params.put("swjgdm", ysxx.getSwcode());
            params.put("zjlx", zjlx);
            params.put("zjhm", yw.getZjhm());
            params.put("ywyzt", "1");
            params.put("rwjzsj", rwjzsj);
            params.put("dbts", buildYwyTaskDbts(yw.getZjhm(), rwjzsj));
            try {
                yjMapper.insertYwyBaTask(params);
                logger.info("预警指标：12704，新增业务员待备任务（税务端），证件号码：{}", yw.getZjhm());
            } catch (Exception e) {
                logger.warn("预警指标：12704，新增业务员待备任务失败，证件号码：{}，原因：{}", yw.getZjhm(), e.getMessage());
            }
        } else if("0".equals(ba.getBazt())){
            // 已有仅保存未提交的备案记录 -> 创建渠道改写为税务端，转入「待备任务」场景，已录入要素保留
            boolean firstInTask = ba.getRwjzsj() == null;
            Map<String, Object> params = new HashMap<>();
            params.put("baid", ba.getBaid());
            if(firstInTask){
                // 首次进入待备任务场景，设定截止时间与提示文案
                params.put("rwjzsj", rwjzsj);
                params.put("dbts", buildYwyTaskDbts(yw.getZjhm(), rwjzsj));
            }
            try {
                yjMapper.updateYwyBaTask(params);
                logger.info("预警指标：12704，业务员未备案记录创建渠道改写为税务端，转入待备任务场景，证件号码：{}，{}",
                        yw.getZjhm(), firstInTask ? "首次生成截止时间" : "沿用首次生成的截止时间，不重新计时");
            } catch (Exception e) {
                logger.warn("预警指标：12704，业务员未备案记录转入待备任务场景失败，证件号码：{}，原因：{}", yw.getZjhm(), e.getMessage());
            }
        } else {
            logger.info("预警指标：12704，业务员备案状态非未备案，不重复生成待备任务，备案状态：{}，证件号码：{}",
                    ba.getBazt(), yw.getZjhm());
        }
    }

    /**
     * 组装待备任务提示文案：姓名为空时只提示证件号码（列表侧姓名为空显示「—」）
     */
    private String buildYwyTaskDbts(String zjhm, Date rwjzsj) {
        return "业务员（" + "证件号码 " + zjhm + "）尚未完成备案，请于 "
                + Tools.format(rwjzsj, "yyyy-MM-dd") + " 前完成备案。";
    }

    /**
     * 127 各指标预警落库
     *
     * <p>提示语在 check 方法内部已通过 setYjMsg 直接赋值，此处直接落库，
     * 不依赖 genNewYjmsg 的 zbcode 分支，避免文案落库为空。
     */
    private void insertYwy127Yjxx(List<YjxxNewVo> list, TaskVo ysxx, Map<String, Long> tbpcMap,
                                  Map yjBmdMap, Map<String, YjzbItemVo> yjzbItemMap, String zbcode) {
        if(list == null || list.isEmpty()){
            return;
        }
        YjzbItemVo itemVo = yjzbItemMap.get(zbcode);
        if(itemVo == null){
            logger.warn("预警指标：{}，未在YJ_DIC_YJZB配置或sysw<>'1'，跳过处理", zbcode);
            return;
        }
        boolean enabled = isQyYjZb(itemVo);
        if(!enabled && MyAppConfig.isClosedYjBreak){
            return;
        }
        ysxx.setYjzbClosedTemp(!enabled);
        Integer score = 0;
        try {
            score = Integer.parseInt(itemVo.getScore());
        } catch (Exception e) {
            logger.warn("预警指标：{}，分值配置异常：{}", zbcode, itemVo.getScore());
        }
        super.insertYjDataYjxx(list, ysxx, tbpcMap, yjBmdMap, zbcode, score);
    }

    /**
     * 查询未申报物流信息的报关单，触发预警
     * @param yjObject
     * @param yjResultList
     * @param threshold
     * @param ckrqStart 出口日期下限(yyyy-MM-dd)：试点企业取试点起始日期，非试点企业取既有默认值
     */
    private void processWsbWlxxBgdh(Map<String, Object> yjObject,List<YjxxNewVo> yjResultList, BigDecimal threshold, String ckrqStart) {
        String wlxxlyDm = (String)yjObject.get("wlxxlyDm");
        BigDecimal mylaj = (BigDecimal)yjObject.get("mylaj");
        Date ckrq = (Date)yjObject.get("ckrq");

        boolean a1 = StringUtils.isBlank(wlxxlyDm);
        boolean a2 = mylaj != null && mylaj.compareTo(threshold) > 0;

        String formatCkrq = Tools.format(ckrq, "yyyy-MM-dd");
        boolean a3 = formatCkrq.compareTo(ckrqStart)>=0;
        if(a1 && a2 && a3){
            YjxxNewVo yjxxVo = new YjxxNewVo();
            yjxxVo.setKprq(formatCkrq);
            yjxxVo.setYj_object((String) yjObject.get("bgdhgbh"));
            yjxxVo.setYj_amt(mylaj.toString());
            yjResultList.add(yjxxVo);
        }
    }

    /**
     * 构建报关单链路信息参数（外贸企业）
     */
    private Map<String, Object> buildBgdwlParamsWm(MtsBgxx121Vo bgd, String djxh,
                                                   String cph, String yqrq, String qyd,
                                                   String wlxxlyDm, String swjgdm,
                                                   Map<String, Object> gysInfo, Map<String, Object> jzxhMap, Integer fhms, Map<String, String> xzqhModelMap, Map<String, String> hgcodeModelMap, Map<String, String> gbcodeModelMap) {
        Map<String, Object> params = new java.util.HashMap<>();
        params.put("djxh", djxh);
        params.put("bgdhgbh", bgd.getBgdhgbh());
        params.put("dlzmh", bgd.getDlzmh());
        params.put("tmsjsffDm", bgd.getTmsjsffDm());
        params.put("mylaj", bgd.getMylaj());
        params.put("spdlDm", bgd.getSpdlDm());
        params.put("ckrq", Tools.parseString2Date(bgd.getCkrq1(), "yyyy-MM-dd"));
        params.put("ysfsDm", bgd.getYsfsDm());
        params.put("hzdwdqDm", bgd.getHzdwdqDm());
        params.put("hggqkaDm", bgd.getHggqkaDm());
        params.put("zzmdgdqszDm", bgd.getZzmdgdqszDm());
        params.put("ckfph", bgd.getCkfph());
        params.put("tydh", bgd.getTydh());
        params.put("wlxxlyDm", wlxxlyDm);
        params.put("cph", cph);
        params.put("yqrq", Tools.parseString2Date(yqrq, "yyyy-MM-dd"));
        params.put("qyd", qyd);

        params.put("jhpzh", bgd.getJhpzh());

        // 使用预查询的供应商信息
        params.put("ghfnsrmc",   gysInfo==null?null:gysInfo.get("XSFMC"));
        params.put("ghfnsrswjg", gysInfo==null?null:gysInfo.get("XSFZGSWJ_DM"));
        params.put("ghfnsrsbh", bgd.getGhfnsrsbh1());

        // 使用预查询的集装箱信息
        params.put("jzxh", jzxhMap.get("JZXH"));
        params.put("jzxsl", jzxhMap.get("JZXSL"));

        // 使用预查询的发货模式
        if(fhms != null){
            if(fhms == 0){
                params.put("fhmsDm", "0");
            }else if(fhms == 1){
                params.put("fhmsDm", "1");
            }else{
                params.put("fhmsDm", "2");
            }
        }

        // 查询风险等级
        String ysfsDm = bgd.getYsfsDm();
        String spdlDm = bgd.getSpdlDm();

        String qycodeHyd;
        if(gysInfo != null && gysInfo.get("XZQH_DM") != null){
            qycodeHyd = xzqhModelMap.get(gysInfo.get("XZQH_DM"));
        }else {
            qycodeHyd = null;
        }
        params.put("qycodeHyd", qycodeHyd);

        String qycodeHg = xzqhModelMap.get(hgcodeModelMap.get(bgd.getHggqkaDm()));
        params.put("qycodeHg", qycodeHg);

        String qycodeMdg = gbcodeModelMap.get(bgd.getZzmdgdqszDm());
        params.put("qycodeMdg", qycodeMdg);

        Map<String,String> fxdjMap = yjMapper.getRiskInfo(swjgdm, ysfsDm, spdlDm, qycodeHyd, qycodeHg, qycodeMdg);

        params.put("fxdjgxrq", new Date());
        if(fxdjMap != null){
            params.put("fxdjDm", fxdjMap.get("FXDJ"));
            params.put("zhfxzs", fxdjMap.get("ZHFXZS"));
        }else {
            //1	常规  2	低风险 3	中风险 4	中高风险 5高风险
            params.put("fxdjDm","5");
            params.put("zhfxzs", null);
        }

        return params;
    }

    /**
     * 商品单价畸高预警 - 外贸企业16101（单笔>=10万元）
     * @param ysxx
     * @param tbpcMap
     * @param yjzbItemVo 参数
     * @param yjBmdMap
     * @param score
     */
    private void checkJgdj16101Wm(TaskVo ysxx, Map<String, Long> tbpcMap, YjzbItemVo yjzbItemVo, Map yjBmdMap, Integer score) {

        String p1val = yjzbItemVo.getP1val();
        String p2val = yjzbItemVo.getP2val();
        String p3val = yjzbItemVo.getP3val();

        if(StringUtils.isEmpty(p1val)
                || StringUtils.isEmpty(p2val)
                || StringUtils.isEmpty(p3val)
                ){
            logger.warn("预警指标：16101，参数未设置完整，跳过处理");
            return;
        }

        YjPramDTO pramDTO = new YjPramDTO();
        pramDTO.setLcslid(ysxx.getLcslid());
        pramDTO.setPval1(p1val);

        String djxh = ysxx.getCpcode();
        pramDTO.setDjxh(new BigDecimal(djxh));

        super.changeDataSource(MultipleDataSourceHolder.JSXT);

        // 统计企业近12个月退税额
        String needYjCon = yjMapper.selectCheckTsehj(djxh, new BigDecimal(p2val));
        // 判断是否满足退税额阈值
        if(StringUtils.isEmpty(needYjCon)){
            super.clearDBType();
            return;
        }

        List<YjxxNewVo> list = yjMapper.selectWmSpdj161(pramDTO);
        List<YjxxNewVo> resultList = new ArrayList<>();
        for (YjxxNewVo vo : list) {

            // 判断单笔退免税额是否>=3万
            BigDecimal tmse = new BigDecimal(vo.getYj_tax() == null ? "0" : vo.getYj_tax());
            if(tmse.compareTo(new BigDecimal(p3val)) < 0){
                continue;
            }

            BigDecimal spdj = new BigDecimal(vo.getSpdj() == null ? "0" : vo.getSpdj());
            // 判断单价是否>=P1VAL(10万)
            if(spdj.compareTo(new BigDecimal(p1val)) >= 0){
                YjxxNewVo yjxxVo = new YjxxNewVo();
                yjxxVo.setYj_record(vo.getYj_record()); // 关联号
                yjxxVo.setYj_object(vo.getBgdno()); // 报关单号
                yjxxVo.setYj_amt(vo.getYj_amt()); // 美元离岸价
                yjxxVo.setYj_tax(vo.getYj_tax()); // 退税额
                yjxxVo.setCmname(vo.getCmname());
                yjxxVo.setSpdj(vo.getSpdj());
                yjxxVo.setPjdj(p1val);
                yjxxVo.setBgdno(vo.getBgdno());
                resultList.add(yjxxVo);
            }
        }

        super.insertYjDataYjxx(resultList, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z16101.getCode(), score);
    }

    /**
     * 商品单价畸高预警 - 外贸企业16102（单价>=100元，偏差度>=3）
     * @param ysxx
     * @param tbpcMap
     * @param p1val 单价阈值（100元）
     * @param p2val 企业近12个月退税额阈值（50万）
     * @param p3val 单笔退免税额阈值（3万）
     * @param p4val 偏差度阈值（3）
     * @param yjBmdMap
     * @param score
     */
    private void checkJgdj16102Wm(TaskVo ysxx, Map<String, Long> tbpcMap, String p1val, String p2val,
                                   String p3val, String p4val, Map yjBmdMap, Integer score) {
        if(StringUtils.isEmpty(p1val)
                || StringUtils.isEmpty(p2val)
                || StringUtils.isEmpty(p3val)
                || StringUtils.isEmpty(p4val)){
            logger.warn("预警指标：16102，参数未设置完整，跳过处理");
            return;
        }

        String djxh = ysxx.getCpcode();

        super.changeDataSource(MultipleDataSourceHolder.JSXT);

        // 统计企业近12个月退税额
        String needYjCon = yjMapper.selectCheckTsehj(djxh, new BigDecimal(p2val));
        // 判断是否满足退税额阈值
        if(StringUtils.isEmpty(needYjCon)){
            super.clearDBType();
            return;
        }

        // 查询外贸企业进货单价信息
        YjPramDTO pramDTO = new YjPramDTO();
        pramDTO.setLcslid(ysxx.getLcslid());
        List<YjxxNewVo> list = yjMapper.selectWmSpdj161(pramDTO);

        List<YjxxNewVo> resultList = new ArrayList<>();
        BigDecimal thresholdP1 = new BigDecimal(p1val);
        BigDecimal thresholdP3 = new BigDecimal(p3val);
        BigDecimal thresholdP4 = new BigDecimal(p4val);

        super.changeDataSource(MultipleDataSourceHolder.TLADMIN);
        for (YjxxNewVo vo : list) {
            // 判断单价是否>=100元
            BigDecimal spdj = new BigDecimal(vo.getSpdj() == null ? "0" : vo.getSpdj());
            if(spdj.compareTo(thresholdP1) < 0){
                continue;
            }
            // 判断单笔退免税额是否>=3万
            BigDecimal tmse = new BigDecimal(vo.getYj_tax() == null ? "0" : vo.getYj_tax());
            if(tmse.compareTo(thresholdP3) < 0){
                continue;
            }

            // 计算偏差度：外贸企业用进货单价与全省外贸企业平均单价比较
            BigDecimal qspjDj = calculateQspjDjWm(vo.getYj_object());
            if(qspjDj.compareTo(BigDecimal.ZERO) <= 0){
                continue;
            }
            BigDecimal pd = spdj.divide(qspjDj, 2, BigDecimal.ROUND_HALF_UP);
            // 判断偏差度是否>=3
            if(pd.compareTo(thresholdP4) >= 0){
                YjxxNewVo yjxxVo = new YjxxNewVo();
                yjxxVo.setYj_record(vo.getYj_record());
                yjxxVo.setYj_object(vo.getBgdno()); // 报关单号
                yjxxVo.setYj_amt(vo.getYj_amt());
                yjxxVo.setYj_tax(vo.getYj_tax());
                yjxxVo.setCmname(vo.getCmname());
                yjxxVo.setSpdj(vo.getSpdj());
                yjxxVo.setPjdj(qspjDj.toString());
                yjxxVo.setOffset(pd.toString());
                yjxxVo.setBgdno(vo.getBgdno());
                resultList.add(yjxxVo);
            }
        }

        super.insertYjDataYjxx(resultList, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z16102.getCode(), score);
    }

    /**
     * 商品单价畸高预警 - 外贸企业16103（单价<100元，偏差度>=5）
     * @param ysxx
     * @param tbpcMap
     * @param p1val 单价阈值（100元，条件是<100）
     * @param p2val 企业近12个月退税额阈值（50万）
     * @param p3val 单笔退免税额阈值（3万）
     * @param p4val 偏差度阈值（5）
     * @param yjBmdMap
     * @param score
     */
    private void checkJgdj16103Wm(TaskVo ysxx, Map<String, Long> tbpcMap, String p1val, String p2val,
                                   String p3val, String p4val, Map yjBmdMap, Integer score) {
        if(StringUtils.isEmpty(p1val) || StringUtils.isEmpty(p2val) || StringUtils.isEmpty(p3val) || StringUtils.isEmpty(p4val)){
            logger.warn("预警指标：16103，参数未设置完整，跳过处理");
            return;
        }

        String djxh = ysxx.getCpcode();

        super.changeDataSource(MultipleDataSourceHolder.JSXT);

        // 统计企业近12个月退税额
        String needYjCon = yjMapper.selectCheckTsehj(djxh, new BigDecimal(p2val));
        // 判断是否满足退税额阈值
        if(StringUtils.isEmpty(needYjCon)){
            super.clearDBType();
            return;
        }

        // 查询外贸企业进货单价信息
        YjPramDTO pramDTO = new YjPramDTO();
        pramDTO.setLcslid(ysxx.getLcslid());
        List<YjxxNewVo> list = yjMapper.selectWmSpdj161(pramDTO);

        List<YjxxNewVo> resultList = new ArrayList<>();
        BigDecimal thresholdP1 = new BigDecimal(p1val);
        BigDecimal thresholdP3 = new BigDecimal(p3val);
        BigDecimal thresholdP4 = new BigDecimal(p4val);

        super.clearDBType();
        for (YjxxNewVo vo : list) {
            // 判断单价是否<100元（注意：条件是小于P1VAL，不是大于）
            BigDecimal spdj = new BigDecimal(vo.getSpdj() == null ? "0" : vo.getSpdj());
            if(spdj.compareTo(thresholdP1) >= 0){
                continue;
            }
            // 判断单笔退免税额是否>=3万
            BigDecimal tmse = new BigDecimal(vo.getYj_tax() == null ? "0" : vo.getYj_tax());
            if(tmse.compareTo(thresholdP3) < 0){
                continue;
            }

            // 计算偏差度
            BigDecimal qspjDj = calculateQspjDjWm(vo.getYj_object());
            if(qspjDj.compareTo(BigDecimal.ZERO) <= 0){
                continue;
            }
            BigDecimal pd = spdj.divide(qspjDj, 2, BigDecimal.ROUND_HALF_UP);
            // 判断偏差度是否>=5
            if(pd.compareTo(thresholdP4) >= 0){
                YjxxNewVo yjxxVo = new YjxxNewVo();
                yjxxVo.setYj_record(vo.getYj_record());
                yjxxVo.setYj_object(vo.getBgdno()); // 报关单号
                yjxxVo.setYj_amt(vo.getYj_amt());
                yjxxVo.setYj_tax(vo.getYj_tax());
                yjxxVo.setCmname(vo.getCmname());
                yjxxVo.setSpdj(vo.getSpdj());
                yjxxVo.setPjdj(qspjDj.toString());
                yjxxVo.setOffset(pd.toString());
                yjxxVo.setBgdno(vo.getBgdno());
                resultList.add(yjxxVo);
            }
        }

        super.insertYjDataYjxx(resultList, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z16103.getCode(), score);
    }

    /**
     * 出口与开票时间间隔预警 - 16201按关联号预警
     * @param ysxx
     * @param tbpcMap
     * @param p1val 退税额阈值（3万元）
     * @param p2val 滞后天数阈值（90天）
     * @param yjBmdMap
     * @param score
     */
    private boolean checkCkkpSjjg16201(TaskVo ysxx, Map<String, Long> tbpcMap, String p1val, String p2val, Map yjBmdMap, Integer score) {
        if(StringUtils.isEmpty(p1val) || StringUtils.isEmpty(p2val)){
            logger.warn("预警指标：16201，参数未设置完整，跳过处理");
            return false;
        }

        super.changeDataSource(MultipleDataSourceHolder.JSXT);

        List<YjxxNewVo> list = yjMapper.selectCkkpSjjg16201(ysxx.getLcslid());
        List<YjxxNewVo> resultList = new ArrayList<>();

        BigDecimal thresholdP1 = new BigDecimal(p1val);
        BigDecimal thresholdP2 = new BigDecimal(p2val);
        for (YjxxNewVo vo : list) {
            BigDecimal tse = new BigDecimal(vo.getYj_tax() == null ? "0" : vo.getYj_tax());
            BigDecimal zhkpts = new BigDecimal(vo.getYj_count() == null ? "0" : vo.getYj_count());

            // 判断退税额>=3万 且 开票滞后>=90天
            if(tse.compareTo(thresholdP1) >= 0 && zhkpts.compareTo(thresholdP2) >= 0){
                YjxxNewVo yjxxVo = new YjxxNewVo();
                yjxxVo.setYj_record(vo.getYj_record());
                yjxxVo.setYj_object(vo.getYj_object()); // /报关单号
                yjxxVo.setYj_tax(vo.getYj_tax()); // 退税额
                yjxxVo.setYj_count(vo.getYj_count()); // 滞后天数
                yjxxVo.setKprq(vo.getKprq()); // 开票日期
                yjxxVo.setYj_amt(vo.getYj_amt());
                yjxxVo.setCkrq(vo.getCkrq());
                resultList.add(yjxxVo);
            }
        }

        super.insertYjDataYjxx(resultList, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z16201.getCode(), score);

        return !CollectionUtils.isEmpty(resultList);
    }

    /**
     * 出口与开票时间间隔预警 - 16202近期滞后开票次数提醒
     * @param ysxx
     * @param tbpcMap
     * @param p1val 统计月数（12个月）
     * @param yjBmdMap
     * @param score
     */
    private void checkCkkpSjjg16202(TaskVo ysxx, Map<String, Long> tbpcMap, String p1val, Map yjBmdMap, Integer score) {
        if(StringUtils.isEmpty(p1val)){
            logger.warn("预警指标：16202，参数未设置完整，跳过处理");
            return;
        }

        int months = Integer.parseInt(p1val);
        Long nsrdzdah = Long.parseLong(ysxx.getNsrdzdah());

        // 查询近12个月16201预警次数
        int count = yjMapper.selectCkkpSjjgCount16202(nsrdzdah, months);

        List<YjxxNewVo> resultList = new ArrayList<>();
        if(count > 0){
            YjxxNewVo yjxxVo = new YjxxNewVo();
            yjxxVo.setYj_count(String.valueOf(count));
            resultList.add(yjxxVo);
        }

        super.insertYjDataYjxx(resultList, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z16202.getCode(), score);
    }

    /**
     * 每美元利润率分析预警 - 16301
     * @param ysxx
     * @param tbpcMap
     * @param p1val 企业近12个月退税额阈值
     * @param p2val 关联号退税额阈值
     * @param p3val 每美元利润率预警线阈值
     * @param yjBmdMap
     * @param score
     */
    private void checkWmqyMmylrl163(TaskVo ysxx, Map<String, Long> tbpcMap, String p1val, String p2val,
                                    String p3val, Map yjBmdMap, Integer score) {
        if(StringUtils.isEmpty(p1val) || StringUtils.isEmpty(p2val) || StringUtils.isEmpty(p3val)){
            logger.warn("预警指标：16301，参数未设置完整，跳过处理");
            return;
        }

        String djxh = ysxx.getCpcode();

        super.changeDataSource(MultipleDataSourceHolder.JSXT);

        // 统计企业近12个月退税额
        String needYjCon = yjMapper.selectCheckTsehj(djxh, new BigDecimal(p1val));
        // 判断是否满足退税额阈值
        if(StringUtils.isEmpty(needYjCon)){
            super.clearDBType();
            return;
        }

        // 查询关联号每美元利润率信息

        List<YjxxNewVo> list;
        try {
            list = yjMapper.selectWmqyMmylrl163(ysxx.getLcslid());
        } catch (Exception e) {
            logger.error("SQL执行异常,SBID:{}",ysxx.getId(),e);
            return;
        }
        List<YjxxNewVo> resultList = new ArrayList<>();

        BigDecimal thresholdP2 = new BigDecimal(p2val);
        BigDecimal thresholdP3 = new BigDecimal(p3val);
        for (YjxxNewVo vo : list) {
            BigDecimal tse = new BigDecimal(vo.getYj_tax() == null ? "0" : vo.getYj_tax());
            BigDecimal mmylr = new BigDecimal(vo.getOffset() == null ? "0" : vo.getOffset());

            // 判断关联号退税额>=P2VAL 且 每美元利润率<P3VAL
            if(tse.compareTo(thresholdP2) >= 0 && mmylr.compareTo(thresholdP3) < 0){
                YjxxNewVo yjxxVo = new YjxxNewVo();
                yjxxVo.setOffset(vo.getOffset()); //每美元利润率
                yjxxVo.setYj_amt(vo.getYj_amt()); // 美元离岸价
                yjxxVo.setYj_tax(vo.getYj_tax()); // 退税额
                yjxxVo.setYj_object(vo.getYj_object());
                yjxxVo.setYj_record(vo.getYj_record());
                resultList.add(yjxxVo);
            }
        }

        super.insertYjDataYjxx(resultList, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z16301.getCode(), score);
    }

    /**
     * 风险企业调查评估 - 16401三三智检红码企业预警
     * @param ysxx
     * @param tbpcMap
     * @param yjBmdMap
     * @param score
     */
    private void checkFxqydcpg16401(TaskVo ysxx, Map<String, Long> tbpcMap, Map yjBmdMap, Integer score) {

        String djxh = ysxx.getCpcode();

        super.changeDataSource(MultipleDataSourceHolder.TLTSSH);

        // 查询三三智检红码等级（3表示红码）
        Integer jkmLevel = yjMapper.selectJkmLevel(djxh);

        List<YjxxNewVo> resultList = new ArrayList<>();
        // 如果是红码企业，则预警
        if(jkmLevel != null && jkmLevel == ConstUtil.JKM_RED){
            YjxxNewVo yjxxVo = new YjxxNewVo();
            yjxxVo.setYj_object(ysxx.getNsrdjno());
            resultList.add(yjxxVo);
        }

        super.insertYjDataYjxx(resultList, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z16401.getCode(), score);
    }

    /**
     * 风险企业调查评估 - 16402日常专项监管疑点企业预警
     * @param ysxx
     * @param tbpcMap
     * @param yjBmdMap
     * @param score
     */
    private void checkFxqydcpg16402(TaskVo ysxx, Map<String, Long> tbpcMap, Map yjBmdMap, Integer score) {

        super.changeDataSource(MultipleDataSourceHolder.JSXT);
        String djxh = yjMapper.selectDjxhByNsrsbh(ysxx.getNsrdjno());
        if(StringUtils.isEmpty(djxh)){
            super.clearDBType();
            logger.warn("未查询到登记序号：{}",ysxx.getNsrdjno());
            return;
        }

        super.changeDataSource(MultipleDataSourceHolder.TLTSSH);
        // 查询专项监管未核实疑点数量
        Integer whsydCount = yjMapper.selectZxzbWhsydCount(new BigDecimal(djxh));

        List<YjxxNewVo> resultList = new ArrayList<>();
        // 如果存在未核实疑点，则预警
        if(whsydCount != null && whsydCount > 0){
            YjxxNewVo yjxxVo = new YjxxNewVo();
            yjxxVo.setYj_count(String.valueOf(whsydCount));
            yjxxVo.setLcslid(ysxx.getLcslid());
            resultList.add(yjxxVo);
        }

        super.insertYjDataYjxx(resultList, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z16402.getCode(), score);
    }

    /**
     * 风险企业调查评估 - 16403建议调评数据未做调评处理预警
     * @param ysxx
     * @param tbpcMap
     * @param p1val 统计月数
     * @param yjBmdMap
     * @param score
     */
    private void checkFxqydcpg16403(TaskVo ysxx, Map<String, Long> tbpcMap, String p1val, Map yjBmdMap, Integer score) {
        if(StringUtils.isEmpty(p1val)){
            logger.warn("预警指标：16403，参数未设置，跳过处理");
            return;
        }
        int months = Integer.parseInt(p1val);
        // 查询16404预警未处理数量
        Integer notProcessedCount = yjMapper.select16404NotProcessedCount(ysxx.getCpcode(), months);

        List<YjxxNewVo> resultList = new ArrayList<>();
        // 如果存在未处理预警，则预警
        if(notProcessedCount != null && notProcessedCount > 0){
            YjxxNewVo yjxxVo = new YjxxNewVo();
            yjxxVo.setYj_count(String.valueOf(notProcessedCount));
            resultList.add(yjxxVo);
        }

        super.insertYjDataYjxx(resultList, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z16403.getCode(), score);
    }

    /**
     * 风险企业调查评估 - 16404三新预警单笔涉税金额超阈值预警
     * @param ysxx
     * @param tbpcMap
     * @param p1val 税额阈值
     * @param yjBmdMap
     * @param score
     */
    private void checkFxqydcpg16404(TaskVo ysxx, Map<String, Long> tbpcMap, String p1val, Map yjBmdMap, Integer score) {
        if(StringUtils.isEmpty(p1val)){
            logger.warn("预警指标：16404，参数未设置，跳过处理");
            return;
        }

        BigDecimal threshold = new BigDecimal(p1val);
        // 查询三新预警涉税金额超阈值数据
        List<YjxxNewVo> list = yjMapper.selectSanxinYjOverThreshold(ysxx.getLcslid(), threshold);

        super.insertYjDataYjxx(list, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z16404.getCode(), score);
    }

    /**
     * 收汇比例偏低预警 - 16601
     * @param ysxx
     * @param tbpcMap
     * @param yjzbItemVo 收汇比例阈值等参数配置
     * @param yjBmdMap
     * @param score
     */
    private void checkShblpd16601(TaskVo ysxx, Map<String, Long> tbpcMap, YjzbItemVo yjzbItemVo, Map yjBmdMap, Integer score) {
        String p1val = yjzbItemVo.getP1val();
        String p2val = yjzbItemVo.getP2val();
        if(StringUtils.isEmpty(p1val) || StringUtils.isEmpty(p2val)){
            logger.warn("预警指标：16601，未设置预警参数值，跳过处理");
            return;
        }

        String djxh = ysxx.getCpcode();

        super.changeDataSource(MultipleDataSourceHolder.JSXT);

        // 查询上年度出口额和收汇额
        Map<String, Object> resultMap = yjMapper.selectShblpd166(djxh);
        super.clearDBType();

        if(resultMap == null){
            logger.warn("未查询到收汇数据：{}",ysxx.getNsrdjno());
            return;
        }

        // CK_MY: 上年度出口美元离岸价
        // SH_MY: 外管局+人民银行收汇美元
        BigDecimal ckMy = resultMap.get("CK_MY") != null ? new BigDecimal(resultMap.get("CK_MY").toString()) : BigDecimal.ZERO;
        BigDecimal shMy = resultMap.get("SH_MY") != null ? new BigDecimal(resultMap.get("SH_MY").toString()) : BigDecimal.ZERO;

        BigDecimal wgjSh = resultMap.get("WGJ_SH") != null ? new BigDecimal(resultMap.get("WGJ_SH").toString()) : BigDecimal.ZERO;
        BigDecimal rmbSh = resultMap.get("RMB_SH") != null ? new BigDecimal(resultMap.get("RMB_SH").toString()) : BigDecimal.ZERO;


        // 如果上年度无出口额，跳过
        if(ckMy.compareTo(new BigDecimal(p2val)) <0){
            return;
        }

        // 计算收汇比例 = 收汇额 / 出口额 * 100
        BigDecimal shbl = shMy.divide(ckMy, 4, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100));
        BigDecimal threshold = new BigDecimal(p1val);

        // 判断收汇比例是否低于阈值
        if(shbl.compareTo(threshold) < 0){
            List<YjxxNewVo> resultList = new ArrayList<>();
            YjxxNewVo yjxxVo = new YjxxNewVo();
            yjxxVo.setYj_amt(ckMy.toString()); // 上年度出口销售额（美元）
            yjxxVo.setYj_tax(shMy.toString()); // 外管局收汇（美元）
            yjxxVo.setCmcode(wgjSh.toString());
            yjxxVo.setCmname(rmbSh.toString());
            yjxxVo.setOffset(shbl.setScale(2, BigDecimal.ROUND_HALF_UP).toString()); // 收汇比例（%）
            resultList.add(yjxxVo);

            super.insertYjDataYjxx(resultList, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z16601.getCode(), score);
        }
    }

    /**
     * 计算外贸企业偏差度 - 查询全省外贸企业平均单价
     * @param spdm 商品代码
     * @return 全省平均单价
     */
    private BigDecimal calculateQspjDjWm(String spdm) {
        // 取商品代码前8位进行匹配
        String spdmPrefix = spdm.length() >= 8 ? spdm.substring(0, 8) : spdm;
        BigDecimal qspjDj = yjMapper.selectQspjDjWm(spdmPrefix);
        return qspjDj != null ? qspjDj : BigDecimal.ZERO;
    }

    /**
     * 异动报关预警逻辑
     * @param ysxx
     * @param tbpcMap
     * @param p1val
     * @param p2val
     * @param yjBmdMap
     * @param score
     */
    private void checkYdbg16001(TaskVo ysxx, Map<String, Long> tbpcMap, String p1val, String p2val, Map yjBmdMap, Integer score) {

        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setLcslid(ysxx.getLcslid());
        pramDTO.setPval1(p1val);
        pramDTO.setPval2(p2val);
        if(StringUtils.isEmpty(p1val)||StringUtils.isEmpty(p2val)){
            logger.warn("预警指标：16001，未设置预警参数值，跳过处理");
            return;
        }

        String djxh = ysxx.getCpcode();
        pramDTO.setDjxh(new BigDecimal(djxh));


        super.changeDataSource(MultipleDataSourceHolder.JSXT);

        /*
         * 1)统计出口企业近12个月退税额，判断退税额合计是否大于等于P1VAL（参数阈值）
         */
        String needYjCon1 = yjMapper.selectCheckTsehj(djxh,new BigDecimal(p1val));
       if(StringUtils.isEmpty(needYjCon1)){
           super.clearDBType();
           return;
       }

        List<CustomsDeclarationVo> retlist = yjMapper.selectDeclarationVos(pramDTO.getLcslid());

        super.changeDataSource(MultipleDataSourceHolder.TLADMIN);
        Map<String, String> xzqhModelMap = localCache.getCodeNameMap(LocalCache.DM_XZQH, DmXzqhModel::getDm, DmXzqhModel::getQycode);
        Map<String, String> hgcodeModelMap = localCache.getCodeNameMap(LocalCache.DM_HGCODE, HgcodeXzqhModel::getHgcode, HgcodeXzqhModel::getXzqhDm);
        Map<String, String> gbcodeModelMap = localCache.getCodeNameMap(LocalCache.DM_GBCODE, DmGbcodeModel::getGbCode, DmGbcodeModel::getQycode);
        List<YjxxNewVo> list = new ArrayList<>();
        for (CustomsDeclarationVo declarationVo : retlist) {
            //美元离岸价是否大于大于等于P2VAL
            if(declarationVo.getMylaj().compareTo(new BigDecimal(p2val))<0){
                continue;
            }
            //是否是水路运输
            String ysfsDm = declarationVo.getYsfsDm();
            if(!ConstUtil.YSFSDM_SLYS.equals(ysfsDm)){
                continue;
            }
            super.changeDataSource(MultipleDataSourceHolder.SZDP);
            String gysxzdm = yjMapper.selectGysxzdm(declarationVo.getJhpzh());

            //商品大类代码
            String spdlDm = declarationVo.getSpdlDm();
            //供应商区域代码
            String gysQycode = xzqhModelMap.get(gysxzdm);

            //启运口岸区域代码
            String hgxzdm = hgcodeModelMap.get(declarationVo.getHggqkaDm());
            String hgkaQycode = xzqhModelMap.get(hgxzdm);

            //目的国区域代码
            String mdgdm = declarationVo.getZzmdgdqszDm();
            String mdgQycode = gbcodeModelMap.get(mdgdm);

            // 检查区域代码是否为空
            if (StringUtils.isEmpty(gysQycode) || StringUtils.isEmpty(hgkaQycode)
                    || StringUtils.isEmpty(mdgQycode) || StringUtils.isEmpty(spdlDm)) {
                continue;
            }

            super.changeDataSource(MultipleDataSourceHolder.TLTSSH);
            // D) 判断是否该链路为低风险链路
            Integer riskCount = yjMapper.checkRiskLink(ysxx.getSwcode(), ysfsDm, spdlDm, gysQycode, hgkaQycode, mdgQycode);

            //低风险链路不存在视为高风险
            if (riskCount == null || riskCount == 0) {
                // 生成预警信息
                YjxxNewVo yjxxNewVo = new YjxxNewVo();
                yjxxNewVo.setYj_record(declarationVo.getGlh());
                yjxxNewVo.setYj_amt(declarationVo.getMylaj().toString());
                yjxxNewVo.setYj_tax(declarationVo.getTse().toString());
                yjxxNewVo.setYjMsg(String.format(
                        "关联号（%s）出口链路【货源地（%s）—启运口岸（%s）—运输方式（%s）—目的国（%s）】为罕见路径或新发路径，请加强审核！",
                        declarationVo.getGlh(),
                        localCache.getNameByCode(LocalCache.DM_XZQH,gysxzdm,  DmXzqhModel::getDm, DmXzqhModel::getMc),
                        localCache.getNameByCode(LocalCache.DM_HGCODE,declarationVo.getHggqkaDm(),  HgcodeXzqhModel::getHgcode, HgcodeXzqhModel::getHgmc),
                        "水陆运输",
                        localCache.getNameByCode(LocalCache.DM_GBCODE,mdgdm,  DmGbcodeModel::getGbCode, DmGbcodeModel::getGbName)
                ));

                list.add(yjxxNewVo);
            }
        }

        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z16001.getCode(),score);

    }

    private void checkYwBgh12001(TaskVo ysxx, Map<String, Long> tbpcMap, String s, String s2,
                                 Map yjBmdMap, Integer score) {

        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setLcslid(ysxx.getLcslid());
        pramDTO.setPval1(s);
        pramDTO.setPval2(s2);

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());

        super.changeDataSource(MultipleDataSourceHolder.JSXT);
        String djxh = yjMapper.selectDjxhByNsrsbh(ysxx.getNsrdjno());
        pramDTO.setDjxh(new BigDecimal(djxh));
        List<YwbgCkeVo> datalist =yjMapper.selectYwBghWm12001(pramDTO);
        super.clearDBType();

        List<YjxxNewVo> list = new ArrayList<>();
        for (YwbgCkeVo ywbgCkeVo : datalist) {
            if(ywbgCkeVo.getLcMylaj().compareTo(BigDecimal.ZERO)>0){
                YjxxNewVo yjxxNewVo = new YjxxNewVo();
                yjxxNewVo.setYj_record(ywbgCkeVo.getLcGlh());

                if(ywbgCkeVo.getMylaj3m().compareTo(new BigDecimal(pramDTO.getPval1()))>=0){
                    yjxxNewVo.setYj_amt(ywbgCkeVo.getMylaj3m().toString());
                    BigDecimal fmt = ywbgCkeVo.getMylaj3m().divide(new BigDecimal(10000L));
                    yjxxNewVo.setYjMsg("为义乌地区报关行报关出口的货物，近3个月内申报出口额"+fmt+"万美元，增长较快，请加强审核。");
                }else if(ywbgCkeVo.getMylajAll().compareTo(new BigDecimal(pramDTO.getPval2()))>=0){
                    yjxxNewVo.setYj_amt(ywbgCkeVo.getMylajAll().toString());
                    BigDecimal fmt = ywbgCkeVo.getMylajAll().divide(new BigDecimal(10000L));
                    yjxxNewVo.setYjMsg("为义乌地区报关行报关出口的货物，2026年4月1日以来累计申报出口额"+fmt+"万美元，请加强审核。");
                }else {
                    continue;
                }
//                else {
//                    yjxxNewVo.setYj_amt(ywbgCkeVo.getLcMylaj().toString());
//                    BigDecimal fmt = ywbgCkeVo.getMylajAll().divide(new BigDecimal(10000L));
//                    yjxxNewVo.setYjMsg("为义乌地区报关行报关出口的货物，2026年4月1日以来累计申报出口额"+fmt+"万美元。");
//                }

                list.add(yjxxNewVo);
            }
        }
        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z12001.getCode(),score);
    }

    private void checkSbhTzb11901(TaskVo ysxx, Map<String, Long> tbpcMap,Map yjBmdMap, Integer score) {
        List<YjxxNewVo> list=new ArrayList<>();
        super.changeDataSource(MultipleDataSourceHolder.JSXT);
        int cnt =yjMapper.selectSbhTzb11901Wm(ysxx.getLcslid());
        super.clearDBType();
        if(cnt==1){
            YjxxNewVo obj=new YjxxNewVo();
            obj.setYj_record("1");
            list.add(obj);
        }
        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z11901.getCode(),score);
    }

    private void checkGhqyhd130(TaskVo ysxx, Map<String, Long> tbpcMap, Map yjBmdMap, Integer score, String hdjglx) {

        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setNsrsbh(ysxx.getNsrdjno());
        pramDTO.setSbid(ysxx.getId());
        pramDTO.setSwjgdm(ysxx.getSwcode());
        pramDTO.setPval1(hdjglx);

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());
        List<YjxxNewVo> list =yjMapper.selectGhqyhd130(pramDTO);

        String zbcode;
        if("1".equals(hdjglx)){
            zbcode=YjzbCodeEnum.Z13001.getCode();
        }else if("2".equals(hdjglx)) {
            zbcode=YjzbCodeEnum.Z13002.getCode();
        }else{
            zbcode=YjzbCodeEnum.Z13003.getCode();
        }

        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,zbcode,score);
    }


    private void checkFirstTsck10301(TaskVo ysxx, Map<String, Long> tbpcMap,Map yjBmdMap, Integer score) {

        List<YjxxNewVo> list=new ArrayList<>();

        super.changeDataSource(MultipleDataSourceHolder.JSXT);
        int cnt =yjMapper.selectFirstTsck10301Wm(ysxx.getLcslid());
        super.clearDBType();

        if(cnt==1){
            list.add(new YjxxNewVo());
        }
        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z10301.getCode(),score);
    }

    private void checkHegs20201(TaskVo ysxx, Map<String, Long> tbpcMap, String s, Map yjBmdMap, Integer score) {
        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setSbid(ysxx.getId());
        pramDTO.setPval1(s);

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());

        List<YjxxNewVo> list =yjMapper.selectHegs20201Wm(pramDTO);
        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z20201.getCode(),score);
    }

    private void checkSpmcByz10501(TaskVo ysxx, Map<String, Long> tbpcMap, String s, Map yjBmdMap, Integer score) {
        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setSbid(ysxx.getId());
        pramDTO.setPval1(s);

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());

        List<YjxxNewVo> list =yjMapper.selectSpmcByz10501(pramDTO);
        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z10501.getCode(),score);
    }

    private void checkHydbyz10401(TaskVo ysxx, Map<String, Long> tbpcMap, String s, Map yjBmdMap, Integer score) {
        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setSbid(ysxx.getId());
        pramDTO.setPval1(s);

        pramDTO.setLcslid(ysxx.getLcslid());

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());

        super.changeDataSource(MultipleDataSourceHolder.JSXT);
        List<YjxxNewVo> list =yjMapper.selectHydbyz10401(pramDTO);
        super.clearDBType();
        
        Iterator<YjxxNewVo> iterator = list.iterator();
        while (iterator.hasNext()) {
            YjxxNewVo yjxxNewVo = iterator.next();
            String djxh = yjxxNewVo.getDjxh();
            String ckbgdh = yjxxNewVo.getYj_object();
            YjxxNewVo hisObj = yjMapper.selectHisYjHydbyz(djxh,ckbgdh);
            if(hisObj != null){
                iterator.remove();
            }
        }

        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z10401.getCode(),score);
    }

    private void checkBghfs11501(TaskVo ysxx, Map<String, Long> tbpcMap, String s, String s2, Map yjBmdMap, Integer score) {
        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setNsrdzdah(Long.parseLong(ysxx.getNsrdzdah()));
        pramDTO.setPval1(s);
        pramDTO.setPval2(s2);
        pramDTO.setSbid(ysxx.getId());
        pramDTO.setCpcode(ysxx.getCpcode());

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());

        List<YjxxNewVo> list =yjMapper.selectBghfsWm11501(pramDTO);
        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z11501.getCode(),score);
    }

    private void checkYcdj11302(TaskVo ysxx, Map<String, Long> tbpcMap, String s, Map yjBmdMap, Integer score) {
        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setSbid(ysxx.getId());
        pramDTO.setPval1(s);
        pramDTO.setCpcode(ysxx.getCpcode());

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());

        List<YjxxNewVo> list =yjMapper.selectYcdj11302Wm(pramDTO);
        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z11302.getCode(),score);
    }

    private void checkSbckka11201(TaskVo ysxx, Map<String, Long> tbpcMap, String s, Map yjBmdMap, Integer score) {
        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setSbid(ysxx.getId());
        pramDTO.setPval1(s);
        pramDTO.setCpcode(ysxx.getCpcode());
        pramDTO.setNsrdzdah(Long.parseLong(ysxx.getNsrdzdah()));

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());

        List<YjxxNewVo> list =yjMapper.selectSbckka11201Wm(pramDTO);
        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z11201.getCode(),score);
    }

    private void checkGhqyhd11101(TaskVo ysxx, Map<String, Long> tbpcMap, String s, Map yjBmdMap, Integer score) {

        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setNsrdzdah(Long.parseLong(ysxx.getNsrdzdah()));
        pramDTO.setSbympc(ysxx.getYjsbympc());
        pramDTO.setPval1(s);
        pramDTO.setSbid(ysxx.getId());
        pramDTO.setCpcode(ysxx.getCpcode());

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());

        List<YjxxNewVo> list =yjMapper.selectGhqyhd11101(pramDTO);
        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z11101.getCode(),score);

    }

    private void checkGhqyhd11102(TaskVo ysxx, Map<String, Long> tbpcMap, String s, Map yjBmdMap, Integer score) {

        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setNsrdzdah(Long.parseLong(ysxx.getNsrdzdah()));
        pramDTO.setPval1(s);
        pramDTO.setSbid(ysxx.getId());
        pramDTO.setCpcode(ysxx.getCpcode());

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());

        List<YjxxNewVo> list =yjMapper.selectGhqyhd11102(pramDTO);
        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z11102.getCode(),score);

    }

    private void checkGhqyhd11103(TaskVo ysxx, Map<String, Long> tbpcMap, String s, Map yjBmdMap, Integer score) {

        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setNsrdzdah(Long.parseLong(ysxx.getNsrdzdah()));
        pramDTO.setPval1(s);
        pramDTO.setSbid(ysxx.getId());
        pramDTO.setCpcode(ysxx.getCpcode());

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());
        List<YjxxNewVo> list =yjMapper.selectGhqyhd11103(pramDTO);
        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z11103.getCode(),score);

    }

    private void checkMgckkaWm10902(TaskVo ysxx, Map<String, Long> tbpcMap, String s, Map yjBmdMap, Integer score) {

        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setNsrdzdah(Long.parseLong(ysxx.getNsrdzdah()));
        pramDTO.setPval1(s);
        pramDTO.setSwjgdm(ysxx.getSwcode());
        pramDTO.setSbid(ysxx.getId());
        pramDTO.setCpcode(ysxx.getCpcode());

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());

        List<YjxxNewVo> list =yjMapper.selectMgCkka10902Wm(pramDTO);
        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z10902.getCode(),score);

    }

    private void checkMgckkaWm10901(TaskVo ysxx, Map<String, Long> tbpcMap, String s, Map yjBmdMap, Integer score) {

        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setNsrdzdah(Long.parseLong(ysxx.getNsrdzdah()));
        pramDTO.setSbympc(ysxx.getYjsbympc());
        pramDTO.setPval1(s);
        pramDTO.setSwjgdm(ysxx.getSwcode());
        pramDTO.setSbid(ysxx.getId());
        pramDTO.setCpcode(ysxx.getCpcode());

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());


        List<YjxxNewVo> list =yjMapper.selectMgCkka10901Wm(pramDTO);
        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z10901.getCode(),score);

    }

    private void checkGfxsp10801(TaskVo ysxx, Map<String, Long> tbpcMap, String s, Map yjBmdMap, Integer score) {
        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setNsrdzdah(Long.parseLong(ysxx.getNsrdzdah()));
        pramDTO.setSwjgdm(ysxx.getSwcode());
        pramDTO.setSbympc(ysxx.getYjsbympc());
        pramDTO.setPval1(s);
        pramDTO.setSbid(ysxx.getId());
        pramDTO.setCpcode(ysxx.getCpcode());

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());

        List<YjxxNewVo> list =yjMapper.selectGfxspWm10801(pramDTO);
        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z10801.getCode(),score);
    }

    private void checkGfxsp10802(TaskVo ysxx, Map<String, Long> tbpcMap, String s, Map yjBmdMap, Integer score) {
        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setNsrdzdah(Long.parseLong(ysxx.getNsrdzdah()));
        pramDTO.setSwjgdm(ysxx.getSwcode());
        pramDTO.setPval1(s);
        pramDTO.setSbid(ysxx.getId());
        pramDTO.setCpcode(ysxx.getCpcode());

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());

        List<YjxxNewVo> list =yjMapper.selectGfxspWm10802(pramDTO);
        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z10802.getCode(),score);
    }


    private void checkYcghs10701(TaskVo ysxx, Map<String, Long> tbpcMap, String s, Map yjBmdMap, Integer score) {

        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setNsrdzdah(Long.parseLong(ysxx.getNsrdzdah()));
        pramDTO.setSbympc(ysxx.getYjsbympc());
        pramDTO.setSwjgdm(ysxx.getSwcode());
        pramDTO.setPval1(s);
        pramDTO.setSbid(ysxx.getId());
        pramDTO.setCpcode(ysxx.getCpcode());

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());

        List<YjxxNewVo> list =yjMapper.selectYcghs10701(pramDTO);
        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z10701.getCode(),score);
    }

    private void checkYcghs10702(TaskVo ysxx, Map<String, Long> tbpcMap, String s, Map yjBmdMap, Integer score) {

        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setNsrdzdah(Long.parseLong(ysxx.getNsrdzdah()));
        pramDTO.setSwjgdm(ysxx.getSwcode());
        pramDTO.setPval1(s);
        pramDTO.setCpcode(ysxx.getCpcode());
        pramDTO.setSbid(ysxx.getId());

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());

        List<YjxxNewVo> list =yjMapper.selectYcghs10702(pramDTO);
        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z10702.getCode(),score);
    }

    private void checkYcghs10703(TaskVo ysxx, Map<String, Long> tbpcMap, String s, Map yjBmdMap, Integer score) {

        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setNsrdzdah(Long.parseLong(ysxx.getNsrdzdah()));
        pramDTO.setPval1(s);
        pramDTO.setSbid(ysxx.getId());
        pramDTO.setCpcode(ysxx.getCpcode());

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());

        List<YjxxNewVo> list =yjMapper.selectYcghs10703(pramDTO);
        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z10703.getCode(),score);
    }

    private void checkCqwsbQrStatus(TaskVo ysxx, Map<String, Long> tbpcMap, Map yjBmdMap, Integer score) {

        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setLcslid(ysxx.getLcslid());

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());

        super.changeDataSource(MultipleDataSourceHolder.JSXT);
        List<Map<String,String>>  retlist = yjMapper.selectMtsmxByLcslid(pramDTO);
        super.clearDBType();

        List<YjxxNewVo> list=new ArrayList<>();
        for (Map<String, String> map : retlist) {
            String djxh = map.get("DJXH");
            String ckbgdh = map.get("CKBGDH");

            int cnt = yjMapper.selectCqwsbConfirmData(djxh,ckbgdh);
            if(cnt>0){
                YjxxNewVo newVo = new YjxxNewVo();
                newVo.setYj_count("1");
                newVo.setYj_object(ckbgdh);
                Object mylajObj = map.get("MYLAJ");
                Object mdtseObj  = map.get("TSE");
                newVo.setYj_amt(mylajObj == null ? "0" : mylajObj.toString());
                newVo.setYj_tax(mdtseObj  == null ? "0" : mdtseObj.toString());
                newVo.setYj_record(map.get("GLH"));
                list.add(newVo);
            }
        }
        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z11701.getCode(),score);
    }

    /**
     * 11702 - 可退税数据超期未确认预警（外贸企业）
     * 条件：征免税属性 IN (0,W) 且 SYSDATE>20290101 且 SYSDATE>CKRQ+36M
     *       且 企业确认状态为"0-未确认" 或 税务审核状态为"2-审核不通过"
     */
    private void checkCqwsbOverdue11702(TaskVo ysxx, Map<String, Long> tbpcMap, Map yjBmdMap, Integer score) {
        YjPramDTO pramDTO = new YjPramDTO();
        pramDTO.setLcslid(ysxx.getLcslid());

        logger.debug("{}-参数：{}", ysxx.getId(), pramDTO.toString());

        super.changeDataSource(MultipleDataSourceHolder.JSXT);
        List<Map<String, String>> retlist = yjMapper.selectMtsmxByLcslid(pramDTO);
        super.clearDBType();

        List<YjxxNewVo> list = new ArrayList<>();
        for (Map<String, String> map : retlist) {
            String djxh = map.get("DJXH");
            String ckbgdh = map.get("CKBGDH");
            int cnt = yjMapper.selectCqwsbKtsOverdueData(djxh,ckbgdh);
            if(cnt>0){
                YjxxNewVo newVo = new YjxxNewVo();
                newVo.setYj_count("1");
                newVo.setYj_object(ckbgdh);
                Object mylajObj = map.get("MYLAJ");
                Object mdtseObj  = map.get("TSE");
                newVo.setYj_amt(mylajObj == null ? "0" : mylajObj.toString());
                newVo.setYj_tax(mdtseObj  == null ? "0" : mdtseObj.toString());
                newVo.setYj_record(map.get("GLH"));
                list.add(newVo);
            }
        }
        super.insertYjDataYjxx(list, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z11702.getCode(), score);
    }

    /**
     * 11703 - 免税数据超期未确认预警（外贸企业）
     * 条件：征免税属性 IN (2,3,4,5,6) 且
     *       ((数据来源=SYSTEM 且 SYSDATE>CKRQ+2M) 或 (数据来源<>SYSTEM 且 SYSDATE>RDRQ+2M))
     *       且 企业确认状态为"0-未确认" 或 税务审核状态为"2-审核不通过"
     */
    private void checkCqwsbOverdue11703(TaskVo ysxx, Map<String, Long> tbpcMap, Map yjBmdMap, Integer score) {
        YjPramDTO pramDTO = new YjPramDTO();
        pramDTO.setLcslid(ysxx.getLcslid());

        logger.debug("{}-参数：{}", ysxx.getId(), pramDTO.toString());

        super.changeDataSource(MultipleDataSourceHolder.JSXT);
        List<Map<String, String>> retlist = yjMapper.selectMtsmxByLcslid(pramDTO);
        super.clearDBType();

        List<YjxxNewVo> list = new ArrayList<>();
        for (Map<String, String> map : retlist) {
            String djxh = map.get("DJXH");
            String ckbgdh = map.get("CKBGDH");
            int cnt = yjMapper.selectCqwsbMsOverdueData(djxh,ckbgdh);
            if(cnt>0){
                YjxxNewVo newVo = new YjxxNewVo();
                newVo.setYj_count("1");
                newVo.setYj_object(ckbgdh);
                Object mylajObj = map.get("MYLAJ");
                Object mdtseObj  = map.get("TSE");
                newVo.setYj_amt(mylajObj == null ? "0" : mylajObj.toString());
                newVo.setYj_tax(mdtseObj  == null ? "0" : mdtseObj.toString());
                newVo.setYj_record(map.get("GLH"));
                list.add(newVo);
            }
        }
        super.insertYjDataYjxx(list, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z11703.getCode(), score);
    }


    private void checkGhqy10203(TaskVo ysxx, Map<String, Long> tbpcMap, String p1val, Map yjBmdMap, Integer score) {

        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setNsrdzdah(Long.parseLong(ysxx.getNsrdzdah()));
        pramDTO.setPval1(p1val);

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());

        super.changeDataSource(MultipleDataSourceHolder.TLADMIN);
        List<YjxxNewVo> list =yjMapper.selectGhqy10203(pramDTO);
        super.insertYjDataYjxx(list,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z10203.getCode(),score);
    }

    private void checkSpdm10102(TaskVo ysxx, Map<String, Long> tbpcMap, String pval1, Map bmdMap, Integer score) {

        YjPramDTO pramDTO=new YjPramDTO();
        pramDTO.setNsrdzdah(Long.parseLong(ysxx.getNsrdzdah()));
        pramDTO.setSbympc(ysxx.getYjsbympc());
        pramDTO.setPval1(pval1);
        pramDTO.setCpcode(ysxx.getCpcode());
        pramDTO.setSbid(ysxx.getId());

        logger.debug("{}-参数：{}",ysxx.getId(),pramDTO.toString());

        List<YjxxNewVo> list =yjMapper.selectSpdmWm10102(pramDTO);
        super.insertYjDataYjxx(list,ysxx,tbpcMap,bmdMap,YjzbCodeEnum.Z10102.getCode(),score);
    }
    /**
     * 12301 外贸企业退税率就高申报预警 - 实现逻辑：
     * 1) 提取退免税额阈值 P1VAL
     * 2) 按批次统计免退税进货明细申报表中 11位商品码+退税率 对应关联号数量、退税额合计
     * 3) 按"企业+商品代码"判断预警信息数据表中是否已存在相同指标，已存在则不再继续判断（避免重复预警）
     * 4) 提取商品码前10位对应出口日期的所有退税率（包括 0、9、13 等）
     * 5) 当11位商品码对应退免税额>阈值，且商品码前10位存在更低退税率时，提示预警信息
     *
     * @param ysxx   任务信息
     * @param tbpcMap 同步批次MAP
     * @param p1val   退免税额阈值
     * @param yjBmdMap 预警白名单MAP
     * @param score   预警分值
     */
    private void checkYjbmtdtshd12301(TaskVo ysxx, Map<String, Long> tbpcMap, String p1val, Map yjBmdMap, Integer score){
        if(StringUtils.isEmpty(p1val)){
            logger.warn("预警指标：12301，参数未设置完整，跳过处理");
            return;
        }

        // 1) 准备参数
        YjPramDTO pramDTO = new YjPramDTO();
        pramDTO.setLcslid(ysxx.getLcslid());
        pramDTO.setPval1(p1val);

        // 2) 查询批次汇总（11位商品码+退税率维度）
        super.changeDataSource(MultipleDataSourceHolder.JSXT);
        List<YjxxNewVo> batchList = yjMapper.selectYjbmtdtshd12301ByBatch(pramDTO);

        // 3) 按"企业+商品代码"判断预警信息数据表中是否已存在相同指标，避免重复预警输出
        super.changeDataSource(MultipleDataSourceHolder.TLADMIN);
        if(batchList != null && !batchList.isEmpty()){
            Iterator<YjxxNewVo> iterator = batchList.iterator();
            while (iterator.hasNext()) {
                YjxxNewVo yjxxVo = iterator.next();
                String nsrdzdah = ysxx.getNsrdzdah();
                String spdm = yjxxVo.getYj_object();
                Integer existFlag = yjMapper.checkExistYj12301(nsrdzdah, spdm, ysxx.getLcslid());
                if(existFlag != null){
                    logger.info("12301预警：企业({})商品代码({})已存在历史预警，跳过", nsrdzdah, spdm);
                    iterator.remove();
                }
            }
        }
        super.insertYjDataYjxx(batchList,ysxx,tbpcMap,yjBmdMap,YjzbCodeEnum.Z12301.getCode(),score);
    }

    /**
     * 12501 - 外贸企业换汇成本超上限预警
     * 条件：退税额合计 >= 超上限预警退税额阈值A 且 换汇成本 >= 换汇成本上限阈值B
     * @param ysxx 任务信息
     * @param tbpcMap 同步批次MAP
     * @param yjzbItemVo 预警指标配置(P1val=退税额阈值A, P2val=换汇成本上限阈值B)
     * @param yjBmdMap 预警名单MAP
     * @param score 预警分值
     */
    private void checkHkbccb12501(TaskVo ysxx, Map<String, Long> tbpcMap, YjzbItemVo yjzbItemVo, Map yjBmdMap, Integer score){
        if(StringUtils.isEmpty(yjzbItemVo.getP1val()) || StringUtils.isEmpty(yjzbItemVo.getP2val())){
            logger.warn("预警指标：12501，参数未设置完整，跳过处理");
            return;
        }

        YjPramDTO pramDTO = new YjPramDTO();
        pramDTO.setLcslid(ysxx.getLcslid());
        pramDTO.setPval1(yjzbItemVo.getP1val());
        pramDTO.setPval2(yjzbItemVo.getP2val());

        super.changeDataSource(MultipleDataSourceHolder.JSXT);
        List<YjxxNewVo> batchList = yjMapper.selectHkbccbByBgdhSx(pramDTO);

        super.insertYjDataYjxx(batchList, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z12501.getCode(), score);

    }

    /**
     * 12502 - 外贸企业换汇成本超下限预警
     * 条件：退税额合计 >= 超下限预警退税额阈值C 且 换汇成本 <= 换汇成本下限阈值D
     * @param ysxx 任务信息
     * @param tbpcMap 同步批次MAP
     * @param yjzbItemVo 预警指标配置(P1val=退税额阈值C, P2val=换汇成本下限阈值D)
     * @param yjBmdMap 预警名单MAP
     * @param score 预警分值
     */
    private void checkHkbccb12502(TaskVo ysxx, Map<String, Long> tbpcMap, YjzbItemVo yjzbItemVo, Map yjBmdMap, Integer score){
        if(StringUtils.isEmpty(yjzbItemVo.getP1val()) || StringUtils.isEmpty(yjzbItemVo.getP2val())){
            logger.warn("预警指标：12502，参数未设置完整，跳过处理");
            return;
        }

        YjPramDTO pramDTO = new YjPramDTO();
        pramDTO.setLcslid(ysxx.getLcslid());
        pramDTO.setPval1(yjzbItemVo.getP1val());
        pramDTO.setPval2(yjzbItemVo.getP2val());

        super.changeDataSource(MultipleDataSourceHolder.JSXT);
        List<YjxxNewVo> batchList = yjMapper.selectHkbccbByBgdhXx(pramDTO);

        super.insertYjDataYjxx(batchList, ysxx, tbpcMap, yjBmdMap, YjzbCodeEnum.Z12502.getCode(), score);
    }

   @Override
    protected String genNewYjmsg(YjxxNewVo yjxxVo, TaskVo ysxx, String zbcode) {
        String yjMsg = "";
        if(YjzbCodeEnum.Z10201.getCode().equals(zbcode)){
            yjMsg = "新增供货商（"+yjxxVo.getYj_object()+"），本期出口金额（"+yjxxVo.getYj_amt()+"）退税额（"+yjxxVo.getYj_tax()+"）";
        }else if(YjzbCodeEnum.Z10202.getCode().equals(zbcode)){
            yjMsg = "新增供货商（"+yjxxVo.getYj_object()+"），六个月内累计出口金额（"+yjxxVo.getYj_amt()+"）退税额（"+yjxxVo.getYj_tax()+"）";
        }else if(YjzbCodeEnum.Z10203.getCode().equals(zbcode)){
            yjMsg = "新增供货商，六个月内累计有（"+yjxxVo.getYj_count()+"）户数，全部出口金额（"+yjxxVo.getYj_amt()+"）退税额（"+yjxxVo.getYj_tax()+"）";
        }else if(YjzbCodeEnum.Z10204.getCode().equals(zbcode)){
            yjMsg = "新增供货商（"+yjxxVo.getYj_object()+"），本期退税额（"+yjxxVo.getYj_tax()+"）超一、二类限额（"+yjxxVo.getOffset()+"），应开展分析核查。";
        }else if(YjzbCodeEnum.Z10205.getCode().equals(zbcode)){
            yjMsg = "新增供货商（"+yjxxVo.getYj_object()+"），本期退税额（"+yjxxVo.getYj_tax()+"）超其他类限额（"+yjxxVo.getOffset()+"），应开展分析核查。";
        }else if(YjzbCodeEnum.Z10701.getCode().equals(zbcode)){
            yjMsg = "异常供货企业（"+yjxxVo.getYj_object()+"），本期出口金额（"+yjxxVo.getYj_amt()+"）退税额（"+yjxxVo.getYj_tax()+"）";
        }else if(YjzbCodeEnum.Z10702.getCode().equals(zbcode)){
            yjMsg = "异常供货企业（"+yjxxVo.getYj_object()+"），六个月内累计出口金额（"+yjxxVo.getYj_amt()+"）退税额（"+yjxxVo.getYj_tax()+"）";
        }else if(YjzbCodeEnum.Z10703.getCode().equals(zbcode)){
            yjMsg = "异常供货企业，六个月内累计有（"+yjxxVo.getYj_count()+"）户数，全部出口金额（"+yjxxVo.getYj_amt()+"）退税额（"+yjxxVo.getYj_tax()+"）";
        }else if(YjzbCodeEnum.Z10801.getCode().equals(zbcode)){
            yjMsg = "敏感出口商品（"+yjxxVo.getYj_object()+"名称"+yjxxVo.getCmname()+"），本期出口金额（"+yjxxVo.getYj_amt()+"）退税额（"+yjxxVo.getYj_tax()+"）";
        }else if(YjzbCodeEnum.Z10802.getCode().equals(zbcode)){
            yjMsg = "敏感出口商品（"+yjxxVo.getYj_object()+"名称"+yjxxVo.getCmname()+"），六个月内累计出口金额（"+yjxxVo.getYj_amt()+"）退税额（"+yjxxVo.getYj_tax()+"）";
        }else if(YjzbCodeEnum.Z10901.getCode().equals(zbcode)){
            yjMsg = "敏感出口口岸（"+yjxxVo.getYj_object()+"名称"+yjxxVo.getHgmc()+"），本期出口金额（"+yjxxVo.getYj_amt()+"）退税额（"+yjxxVo.getYj_tax()+"）";
        }else if(YjzbCodeEnum.Z10902.getCode().equals(zbcode)){
            yjMsg = "敏感出口口岸（"+yjxxVo.getYj_object()+"名称"+yjxxVo.getHgmc()+"），六个月内累计出口金额（"+yjxxVo.getYj_amt()+"）退税额（"+yjxxVo.getYj_tax()+"）";
        }else if(YjzbCodeEnum.Z11101.getCode().equals(zbcode)){
            yjMsg = "供货企业（"+yjxxVo.getYj_object()+"）存在异常函调，本期出口金额（"+yjxxVo.getYj_amt()+"）退税额（"+yjxxVo.getYj_tax()+"）";
        }else if(YjzbCodeEnum.Z11102.getCode().equals(zbcode)){
            yjMsg = "供货企业（"+yjxxVo.getYj_object()+"）存在异常函调，六个月内累计出口金额（"+yjxxVo.getYj_amt()+"）退税额（"+yjxxVo.getYj_tax()+"）";
        }else if(YjzbCodeEnum.Z11103.getCode().equals(zbcode)){
            yjMsg = "供货企业存在异常函调，六个月内累计有（"+yjxxVo.getYj_count()+"）户数，全部出口金额（"+yjxxVo.getYj_amt()+"）退税额（"+yjxxVo.getYj_tax()+"）";
        }else if(YjzbCodeEnum.Z11201.getCode().equals(zbcode)){
            yjMsg = "关联号（"+yjxxVo.getYj_record()+"），申报口岸（"+yjxxVo.getSbka()+"名称"+yjxxVo.getSbkamc()+"）与出口口岸（"+yjxxVo.getYj_object()+"名称"+yjxxVo.getCkkamc()+"）不一致，出口金额（"+yjxxVo.getYj_amt()+"）退税额（"+yjxxVo.getYj_tax()+"）";
        }else if(YjzbCodeEnum.Z11302.getCode().equals(zbcode)){
            yjMsg = "商品代码（"+yjxxVo.getYj_object()+"）单价（"+yjxxVo.getSpdj()+"）超过全省平均100%以上，出口金额（"+yjxxVo.getYj_amt()+"）退税额（"+yjxxVo.getYj_tax()+"）";
        }else if(YjzbCodeEnum.Z11501.getCode().equals(zbcode)){
            yjMsg = "报关行分散预警，六个月内报关行个数（"+yjxxVo.getBghsl()+"），而报关单明细笔数（"+yjxxVo.getBgdsl()+"）";
        }else if(YjzbCodeEnum.Z20201.getCode().equals(zbcode)){
            yjMsg = "报关单（"+yjxxVo.getYj_object()+"），霍尔果斯口岸出口的皮毛类商品（"+yjxxVo.getCmcode()+"），请加强审核！";
        }else if(YjzbCodeEnum.Z10401.getCode().equals(zbcode)){
            yjMsg = "关联号（"+yjxxVo.getYj_record()+")下报关单的货源地（"+yjxxVo.getHzdwdqdm()+yjxxVo.getHzdwdqMc()+"）与供货商（"+yjxxVo.getGhfns_no()+"）不一致，出口金额（"+yjxxVo.getYj_amt()+"）退税额（"+yjxxVo.getYj_tax()+"）";
        }else if(YjzbCodeEnum.Z10301.getCode().equals(zbcode)){
            yjMsg = "出口企业首次申报出口退（免）税，实地核查尚未结束。";
        }else if(YjzbCodeEnum.Z10501.getCode().equals(zbcode)){
            yjMsg = "关联号（"+yjxxVo.getYj_record()+")下报关单商品代码（"+yjxxVo.getYj_object()+"）出口商品名称（" +
                    yjxxVo.getHgcmname()+"）与进货商品名称（"+yjxxVo.getCmname()+"）不一致，出口金额（"+yjxxVo.getYj_amt()+"）退税额（"+yjxxVo.getYj_tax()+"）";
        }else if(YjzbCodeEnum.Z13001.getCode().equals(zbcode)){
            yjMsg = "对供货企业（"+yjxxVo.getGhfns_no()+yjxxVo.getYj_object()+"）的发函尚未收到回函（"+yjxxVo.getYj_record()+"）,请加强审核，本次申报涉及不含税金额（" +
                    yjxxVo.getYj_amt()+"元）,退税额（"+yjxxVo.getYj_tax()+"元）。";
        }else if(YjzbCodeEnum.Z13002.getCode().equals(zbcode)){
            yjMsg = "对供货企业（"+yjxxVo.getGhfns_no()+yjxxVo.getYj_object()+"）的回函类型为异常但尚无处理意见（"+yjxxVo.getYj_record()+"）,请加强审核，本次申报涉及不含税金额（" +
                    yjxxVo.getYj_amt()+"元）,退税额（"+yjxxVo.getYj_tax()+"元）。";
        }else if(YjzbCodeEnum.Z13003.getCode().equals(zbcode)){
            yjMsg = "对供货企业（"+yjxxVo.getGhfns_no()+yjxxVo.getYj_object()+"）的复函处理意见存在不予退免税情形（"+yjxxVo.getYj_record()+"）,请结合复函情况加强审核，本次申报涉及不含税金额（" +
                    yjxxVo.getYj_amt()+"元）,退税额（"+yjxxVo.getYj_tax()+"元）。";
        }else if(YjzbCodeEnum.Z11701.getCode().equals(zbcode)){
            yjMsg = "该报关单（"+yjxxVo.getYj_object()+"）已申报征税或免税，请核实是否给予退税";
        }else if(YjzbCodeEnum.Z11702.getCode().equals(zbcode)){
            yjMsg = "该报关单（"+yjxxVo.getYj_object()+"）可退税数据超期未确认，请核实处理";
        }else if(YjzbCodeEnum.Z11703.getCode().equals(zbcode)){
            yjMsg = "该报关单（"+yjxxVo.getYj_object()+"）免税数据超期未确认，请核实处理";
        }else if(YjzbCodeEnum.Z11901.getCode().equals(zbcode)){
            yjMsg = "外贸企业申报数据存在免退税调整申报表";
        }else if(YjzbCodeEnum.Z16101.getCode().equals(zbcode)){
            yjMsg = "报关单（"+yjxxVo.getBgdno()+"）申报商品（"+yjxxVo.getCmname()+"）对应计税依据单价（"+yjxxVo.getSpdj()+"）大于"+yjxxVo.getPjdj()+"，请加强审核！";
        }else if(YjzbCodeEnum.Z16102.getCode().equals(zbcode)){
            yjMsg = "报关单（"+yjxxVo.getBgdno()+"）申报商品（"+yjxxVo.getCmname()+"）对应计税依据单价（"+yjxxVo.getSpdj()+"）高于全省平均单价（"+yjxxVo.getPjdj()+"），偏差度（"+yjxxVo.getOffset()+"），请加强审核！";
        }else if(YjzbCodeEnum.Z16103.getCode().equals(zbcode)){
            yjMsg = "报关单（"+yjxxVo.getBgdno()+"）申报商品（"+yjxxVo.getCmname()+"）对应计税依据单价（"+yjxxVo.getSpdj()+"）高于全省平均单价（"+yjxxVo.getPjdj()+"），偏差度（"+yjxxVo.getOffset()+"），请加强审核！";
        }else if(YjzbCodeEnum.Z16201.getCode().equals(zbcode)){
            yjMsg = "报关单（"+yjxxVo.getYj_object()+"）出口日期（"+yjxxVo.getCkrq()+"）开票日期（"+yjxxVo.getKprq()+"）间隔时间较长，请加强审核！";
        }else if(YjzbCodeEnum.Z16202.getCode().equals(zbcode)){
            yjMsg = "该企业近期出口与开票时间间隔预警（"+yjxxVo.getYj_count()+"）次，请关注！";
        }else if(YjzbCodeEnum.Z16301.getCode().equals(zbcode)){
            yjMsg = "报关单（"+yjxxVo.getYj_object()+"）每美元利润率（"+yjxxVo.getOffset()+"）低于预警线，请加强审核！";
        }else if(YjzbCodeEnum.Z16401.getCode().equals(zbcode)){
            yjMsg = "该企业上年度三三智检评定为红码企业，请加强审核！";
        }else if(YjzbCodeEnum.Z16402.getCode().equals(zbcode)){
            yjMsg = "该企业存在日常专项监管疑点“出口日期早于供货企业成立日期”未核实，请加强审核！";
        }else if(YjzbCodeEnum.Z16403.getCode().equals(zbcode)){
            yjMsg = "该企业近期存在（"+yjxxVo.getYj_count()+"）笔建议转调查评估排除疑点数据未作调查评估！";
        }else if(YjzbCodeEnum.Z16406.getCode().equals(zbcode)){
            yjMsg = "供货企业（"+yjxxVo.getYj_object()+"）正在函调尚未回函，请加强审核！";
        }else if(YjzbCodeEnum.Z16601.getCode().equals(zbcode)){
            yjMsg = "该企业上年度出口销售额合计（"+yjxxVo.getYj_amt()+"）美元，外管局收汇（"+yjxxVo.getCmcode()+"）美元，人民币收汇折美元（"+yjxxVo.getCmname()+"），收汇比例（"+yjxxVo.getOffset()+"）偏低。";
        }else if(YjzbCodeEnum.Z12101.getCode().equals(zbcode)){
            yjMsg = "报关单（"+yjxxVo.getYj_object()+"）出口日期（"+yjxxVo.getKprq()+"），企业未按要求报送国内物流信息，请注意审核！";
        }else if(YjzbCodeEnum.Z12102.getCode().equals(zbcode)){
            yjMsg = "报关单（"+yjxxVo.getYj_object()+"）出口销售额（"+yjxxVo.getYj_amt()+"），企业填报的出口发票号码（"+yjxxVo.getYj_record()+"）不存在，请注意审核！";
        }else if(YjzbCodeEnum.Z12301.getCode().equals(zbcode)){
            yjMsg = "外贸企业11位商品代码（"+yjxxVo.getYj_object()+"）退税率（"+yjxxVo.getFoo()+"）就高申报，申报笔数（"+yjxxVo.getYj_count()+"），退免税额合计：（"+yjxxVo.getYj_tax()+"）元，请加强审核！";
        }else if(YjzbCodeEnum.Z12501.getCode().equals(zbcode)){
            yjMsg = "报关单号（"+yjxxVo.getYj_object()+"）的换汇成本：（"+yjxxVo.getOffset()+"），超过预警上限：（"+yjxxVo.getSpdj()+"），退税额：（"+yjxxVo.getYj_tax()+"）。";
        }else if(YjzbCodeEnum.Z12502.getCode().equals(zbcode)){
            yjMsg = "报关单号（"+yjxxVo.getYj_object()+"）的换汇成本：（"+yjxxVo.getOffset()+"），超过预警下限：（"+yjxxVo.getSpdj()+"），退税额：（"+yjxxVo.getYj_tax()+"）。";
        }else if(StringUtils.isNotBlank(yjxxVo.getYjMsg())){
            return yjxxVo.getYjMsg();
        }


        return yjMsg;
    }
}
