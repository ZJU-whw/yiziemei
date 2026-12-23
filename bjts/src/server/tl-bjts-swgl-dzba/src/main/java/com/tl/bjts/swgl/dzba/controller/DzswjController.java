package com.tl.bjts.swgl.dzba.controller;

import cn.hutool.core.codec.Base64;
import com.tl.bjts.swgl.dzba.exception.BusinessException;
import com.tl.bjts.swgl.dzba.model.Enum.DzswjZnhdMethodEnum;
import com.tl.bjts.swgl.dzba.model.ResultCode;
import com.tl.bjts.swgl.dzba.model.dto.dzswj.DzswjZnhdV2DTO;
import com.tl.bjts.swgl.dzba.model.vo.dzswj.DzswjZnhdV2VO;
import com.tl.bjts.swgl.dzba.service.InterchangeService;
import com.tl.bjts.swgl.dzba.utils.SysConst;
import com.tl.common.ext.exception.TlBusinessException;
import com.tl.common.ext.utils.BaseController;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.Objects;
import java.util.UUID;

/**
 * @author : likun
 * @description : 电子税务局控制器
 * 1、支持电子税务局征纳互动
 * @date : 2026/4/13 16:50
 */
@RestController
@RequestMapping("gateway.do")
public class DzswjController extends BaseController {
    private static final Logger LOGGER = LoggerFactory.getLogger(DzswjController.class);
    @Autowired
    private InterchangeService interchangeService;

    /**
     * 电子税务局征纳互动数据交互接口（基于征纳互动快捷入口机制）
     * <p>
     * 该接口为征纳互动V2版本的数据交互入口，从HTTP请求头中获取纳税人识别号，
     * 从URL参数中获取方法名，从请求体中获取Base64编码的业务报文并解码后，
     * 调用服务层将method映射为内部bizid进行业务处理，最终返回Base64编码的响应数据。
     * </p>
     *
     * @param request HTTP请求对象，包含：
     *                - Header: nsrsbh（纳税人识别号）
     *                - URL参数: method（接口方法名）
     *                - Body: JSON格式的业务数据（DzswjZnhdV2DTO），其中data字段为Base64编码的业务报文
     * @return DzswjZnhdV2VO 响应对象，包含：
     *         - code: 响应码，"0"表示成功，其他表示失败
     *         - msg: 响应消息
     *         - data: 响应数据（Base64编码的业务报文）
     */
    @PostMapping
    public DzswjZnhdV2VO interchange(HttpServletRequest request) {
        DzswjZnhdV2VO rtn = new DzswjZnhdV2VO();
        String nsrsbh = request.getHeader(SysConst.NSRSBH_LABEL);
        // 征纳互动流水号，取请求url中流水号参数
        String transnoZnhd = request.getParameter(SysConst.TRANSNO_LABEL);
        String method = request.getParameter(SysConst.METHOD_LABEL);
        // 后续易税云请求取请求流水号
        if (StringUtils.isBlank(transnoZnhd)) {
            transnoZnhd = UUID.randomUUID().toString().replace("-", "");
        }
        try {
            /*
             * "获取备案单证用户信息"接口无需业务报文，跳过请求体解析和Base64解码；
             * 其余接口需从请求体中提取DzswjZnhdV2DTO，并将Base64编码的data字段解码为原始JSON
             */
            String dataJson = null;
            if (!Objects.equals(DzswjZnhdMethodEnum.DZBA_NSRXX_GET.getMethod(), method)) {
                DzswjZnhdV2DTO dto = getAndCheckParam(request.getInputStream(), DzswjZnhdV2DTO.class);
                String dataJsonBase64 = dto.getData();
                if (StringUtils.isNotBlank(dataJsonBase64)) {
                    dataJson = Base64.decodeStr(dataJsonBase64);
                }
            }

            // 校验必填参数
            if (StringUtils.isBlank(nsrsbh)) {
                throw new BusinessException("请求参数错误:【纳税人识别号】不能为空");
            }
            if (StringUtils.isBlank(method)) {
                throw new BusinessException("请求参数错误:【方法名】不能为空");
            }

            return interchangeService.dataInterchangeDzswj(nsrsbh, method, dataJson, transnoZnhd);
        } catch (TlBusinessException e) {
            // 业务异常：记录错误码和错误信息到响应对象
            LOGGER.error("transnoZnhd：{}，[nsrsbh：{}，method：{}]征纳互动交互失败,错误信息：{}", transnoZnhd, nsrsbh, method, e.getSubMsg());
            rtn.setCode(String.valueOf(e.getCode()));
            rtn.setMsg(e.getSubMsg());
        } catch (BusinessException e) {
            LOGGER.error("transnoZnhd：{}，[nsrsbh：{}，method：{}]征纳互动交互失败,错误信息：{}", transnoZnhd, nsrsbh, method, e.getMsg());
            rtn.setCode(String.valueOf(e.getCode()));
            rtn.setMsg(e.getMsg());
        } catch (Exception e) {
            // 系统异常：返回统一的"系统繁忙"错误信息
            LOGGER.error("transnoZnhd：{}，[nsrsbh：{}，method：{}]征纳互动交互失败,错误信息：", transnoZnhd, nsrsbh, method, e);
            rtn.setCode(String.valueOf(ResultCode.SERVICE_BUSY.getCode()));
            rtn.setMsg(ResultCode.SERVICE_BUSY.getMsg());
        }
        return rtn;
    }

}
