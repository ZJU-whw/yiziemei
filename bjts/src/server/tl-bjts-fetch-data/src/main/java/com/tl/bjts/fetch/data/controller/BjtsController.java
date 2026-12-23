package com.tl.bjts.fetch.data.controller;

import com.tl.bjts.fetch.data.exception.ResultException;
import com.tl.bjts.fetch.data.model.SimpleResult;
import com.tl.bjts.fetch.data.service.FirstBaService;
import com.tl.bjts.fetch.data.service.FpService;
import com.tl.bjts.fetch.data.service.SyncOnlineService;
import com.tl.bjts.fetch.data.service.ThirdService;
import com.tl.bjts.fetch.data.utils.Tools;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;
/**
 * @Author：Mamf
 * @Date: 2019/5/24.
 * @Description:
 */
@RestController
public class BjtsController {

    @Autowired
    ThirdService thirdService;

    @Autowired
    FirstBaService firstBaService;

    @Autowired
    SyncOnlineService syncOnlineService;

    @Autowired
    FpService fpService;

    @RequestMapping("rpc/bizAction")
    public SimpleResult bizAction(HttpServletRequest req, HttpServletResponse res) throws Exception {
        SimpleResult<String> rtn=new SimpleResult<>();

       //返回数据。由于不同的操作，可能返回不同格式的数据。这里区分开来。
        JSONObject jsonObj = null; //JSON对象格式的返回数据
        JSONObject reqData = Tools.readJsonData(req);// 对请求的json数据进行解析
        try {
            String funcNo = reqData.getString("funcNo"); // 功能号
            int srv;
            if (StringUtils.isNotBlank(funcNo)) {
                srv = Integer.parseInt(funcNo);
            } else {
                throw new ResultException("996", "无效的功能号");
            }

            switch (srv) {
                case 10: // 获取审核系统企业备案信息服务（企业首次备案）(不在使用)
                    jsonObj = firstBaService.getBaFromShxt(reqData);
                    break;
                case 11: // 获取金三企业备案信息服务（企业首次备案）
                    jsonObj = firstBaService.getBaFromJs(reqData);
                    break;
                case 12: // 同步临时档案表至局端服务（企业首次备案）
                    jsonObj = firstBaService.syncTempDabToinner(reqData);
                    break;
                case 19: // 在线撤回服务
                    jsonObj = syncOnlineService.withDrawOnline(reqData);
                    break;
                case 20: // 在线更新汇总表启用标记
                    jsonObj = syncOnlineService.updateHzQybjOnline(reqData);
                    break;
                case 22: // 在线获取企业信息（包括扩展表信息）
                    jsonObj = syncOnlineService.getNsrJbxxKzxx(reqData);
                    break;
                case 24: // 对云平台sb_sbxx_hz表中sbzt_dm = '20'长期不能同步回来的数据主动向局端发起请求，同步相关数据
                    jsonObj = syncOnlineService.remedySbxx(reqData);
                    break;
                case 25: // 增值税申报-纳税反馈
                    jsonObj = syncOnlineService.zzsNsfk(reqData);
                    break;
                case 26: // 先退税后核销申报附表,获取累计值
                    jsonObj = syncOnlineService.getXthhLjdata(reqData);
                    break;
                case 27: // 应税服务收讫,获取累计值
                    jsonObj = syncOnlineService.getLsvYsfwFwsyLjdata(reqData);
                    break;
                case 100: // 发票处理服务（智能配单-在线同步发票）
                    jsonObj = fpService.dealFp(reqData);
                    break;
                case 201: // 发票认证信息查询服务（第三方接口服务）
                    jsonObj = thirdService.queryJxfpRzxx(reqData);
                    break;
                case 202: // 免退税明细查询服务（第三方接口服务）
                    jsonObj = thirdService.queryWmmtsMxxx(reqData);
                    break;

                default:
                    throw new ResultException("996", "无效的功能号");
            }

        }catch (ResultException e){
            jsonObj = Tools.genExceptionRet(e);

            Object retCode = jsonObj.get("retCode");
            if(retCode!=null){
                rtn.setCode(Integer.parseInt((String)retCode));
                rtn.setMsg((String)jsonObj.get("retMessage"));
            }
        }catch (Throwable t) {
            jsonObj = Tools.genExceptionRet(t);
            Object retCode = jsonObj.get("retCode");
            if(retCode!=null){
                rtn.setCode(Integer.parseInt((String)retCode));
                rtn.setMsg((String)jsonObj.get("retMessage"));
            }
        }

        rtn.setData(jsonObj.toString());

        return rtn;

    }
}
