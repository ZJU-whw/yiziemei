package com.tl.bjts.fetch.data.utils;

import com.tl.bjts.fetch.data.model.dto.fwzx.GdzsBgdInnerDTO;
import com.tl.bjts.fetch.data.model.dto.fwzx.XhjgRequestDTO;
import com.tl.bjts.fetch.data.model.vo.fwzx.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * @描述: 测试数据
 *    主要为从内网获取的数据
 * @作者: likun
 * @时间: 2021/1/12 18:30
 */
public class TestData {
    /**
     * 获取报关单申报状态
     * @param bgdDTOS
     * @return
     */
    public static List<GdzsBgdVO> testData4BgdState(List<GdzsBgdInnerDTO> bgdDTOS){
        List<GdzsBgdVO> gdzsBgdVOS = new ArrayList<>();
          for(GdzsBgdInnerDTO innerDTO : bgdDTOS){
              GdzsBgdVO gdzsBgdVO = new GdzsBgdVO();
              gdzsBgdVO.setHgbgdh(innerDTO.getHgbgdh());
              gdzsBgdVO.setBgdflag(ParamUtils.GDZS_BGD_FLAG_KSB);
              gdzsBgdVOS.add(gdzsBgdVO);
          }
          return gdzsBgdVOS;
    }

    /**
     * 可退税报关单提醒
     * @return
     */
    public static  List<KtsbgdVo> testData4Ktsbgd(){
        List<KtsbgdVo > list = new ArrayList<>();
        KtsbgdVo ktsbgdVo = new KtsbgdVo();
        ktsbgdVo.setHgbgdh("010120150515164607");
        list.add(ktsbgdVo);
        return list;
    }

    /**
     * 实际退税信息
     * @return
     */
    public static  List<SjtsVO> testData4Sjts(){
        List<SjtsVO> list = new ArrayList<>();
        SjtsVO sjtsVO = new SjtsVO();
        sjtsVO.setSbrq("2020-12-12");
        sjtsVO.setSbpc("01");
        sjtsVO.setThskjrq("2020-12-20");
        sjtsVO.setThsbh("9133010871548570XB");
        sjtsVO.setTse(new BigDecimal(24563.21));
        sjtsVO.setZtse(new BigDecimal(2000.00));
        sjtsVO.setLcslid("985230L8720975K112387309654");

        SjtsVO sjtsVO2 = new SjtsVO();
        sjtsVO2.setSbrq("2020-12-12");
        sjtsVO2.setSbpc("02");
        sjtsVO2.setThskjrq("2020-12-21");
        sjtsVO2.setThsbh("9133010871548570XB");
        sjtsVO2.setTse(new BigDecimal(3786542.90));
        sjtsVO2.setZtse(new BigDecimal(40000.30));
        sjtsVO2.setLcslid("485230L8720975K11238730965K");
        list.add(sjtsVO);
        list.add(sjtsVO2);
        return list;
    }

    /**
     * 可退税报关单提醒
     * @return
     */
    public static XhjgRequestVO testData4Xhxx(XhjgRequestDTO dto){
        XhjgRequestVO vo = new XhjgRequestVO();
        vo.setNsrsbh(dto.getNsrsbh());
        vo.setHcyy("信息不对");
        vo.setHcsj("2020-12-28");
        vo.setDcpgyj("请重新申报，然后核查");
        return vo;
    }

    /**
     * 报关单主表数据
     * @return
     */
    public static  List<BgdMainVo> testData4BgdMain(){
        List<BgdMainVo> list = new ArrayList<>();
        BgdMainVo mainVo = new BgdMainVo();
        mainVo.setNsrdzdah(new BigDecimal(96034));
        mainVo.setBgd_main("010120160000085949()");
        mainVo.setBa_no("12345678!");
        mainVo.setJydwmc("小张@");
        mainVo.setHgcode("T001*");
        mainVo.setCkrq(DateUtils.strToDateTime("2020-12-26","yyyy-MM-dd"));
        mainVo.setBgrq(DateUtils.strToDateTime("2020-12-29","yyyy-MM-dd"));
        mainVo.setHzdwmc("未知,");
        mainVo.setYsfs("0110");
        mainVo.setTransport_name("11650.987612563877<>");
        mainVo.setTydh("0571-89012453");
        mainVo.setSbdwmc("西湖区文三路|");
        mainVo.setTdcode("0001_");
        mainVo.setZmxz("测试%");
        mainVo.setGbcode("0110^");
        mainVo.setYdg(null);
        mainVo.setZyg(null);
        mainVo.setHzdwdqdm(null);
        mainVo.setXkzh(null);
        mainVo.setCjfs(null);
        mainVo.setYf_flag(null);
        mainVo.setYfbz(null);
        mainVo.setYfl(new BigDecimal(12.32));
        mainVo.setBf_flag(null);
        mainVo.setBfbz(null);
        mainVo.setBfl(new BigDecimal(7.00));
        mainVo.setZf_flag(null);
        mainVo.setZfbz(null);
        mainVo.setZfl(new BigDecimal(13.00));
        mainVo.setHtxy_no("HT098761276+");
        mainVo.setJs(new BigDecimal(123.00));
        mainVo.setBz_zl(null);
        mainVo.setMz(new BigDecimal(100));
        mainVo.setJz(new BigDecimal(90));
        mainVo.setJzxh(null);
        mainVo.setSfdz(null);
        mainVo.setBjmm(null);
        list.add(mainVo);
        return list;
    }

    public static List<BgdSubVo> testData4BgdSub(){
        List<BgdSubVo> list = new ArrayList<>();
        BgdSubVo bgdSubVo = new BgdSubVo();
        bgdSubVo.setNsrdzdah(new BigDecimal(96034));
        bgdSubVo.setBgd_main("010120160000085949");
        bgdSubVo.setBgd_no("12345678");
        bgdSubVo.setItem_no("1");
        bgdSubVo.setSpdm("2916392000");
        bgdSubVo.setSpmc("酮基布洛芬");
        bgdSubVo.setSpggxh("商品规格型号");
        bgdSubVo.setUnit_fd("千克");
        bgdSubVo.setQnt_fd(new BigDecimal(100.0000));
        bgdSubVo.setUnit_snd("035");
        bgdSubVo.setUnit_cj("千克");
        bgdSubVo.setQnt_cj(new BigDecimal(100.0000));
        bgdSubVo.setZzmdg(null);
        bgdSubVo.setCjdj(new BigDecimal(10.00));
        bgdSubVo.setCjzj(new BigDecimal(1000.00));
        bgdSubVo.setCjbz(null);
        bgdSubVo.setRmbamt(new BigDecimal(1234567.98));
        bgdSubVo.setUsdamt(new BigDecimal(67549.78));
        bgdSubVo.setZmxz(null);
        bgdSubVo.setTssbqnt(new BigDecimal(876));
        bgdSubVo.setTssbrmbamt(new BigDecimal(239876));
        bgdSubVo.setTssbusdamt(new BigDecimal(8764.23));
        bgdSubVo.setDlsbqnt(new BigDecimal(876));
        bgdSubVo.setDlsbrmbamt(new BigDecimal(67843.08));
        bgdSubVo.setDlsbusdamt(new BigDecimal(7654));
        bgdSubVo.setTysbqnt(BigDecimal.ZERO);
        bgdSubVo.setTysbrmbamt(BigDecimal.ZERO);
        bgdSubVo.setTysbusdamt(BigDecimal.ZERO);

        BgdSubVo bgdSubVo2 = new BgdSubVo();
        bgdSubVo2.setNsrdzdah(new BigDecimal(96034));
        bgdSubVo2.setBgd_main("010120160000085949");
        bgdSubVo2.setBgd_no("12345678");
        bgdSubVo2.setItem_no("2");
        bgdSubVo2.setSpdm("2916392000");
        bgdSubVo2.setSpmc("酮基布洛芬");
        bgdSubVo2.setSpggxh("商品规格型号");
        bgdSubVo2.setUnit_fd("千克");
        bgdSubVo2.setQnt_fd(new BigDecimal(100.0000));
        bgdSubVo2.setUnit_snd("035");
        bgdSubVo2.setUnit_cj("千克");
        bgdSubVo2.setQnt_cj(new BigDecimal(100.0000));
        bgdSubVo2.setZzmdg(null);
        bgdSubVo2.setCjdj(new BigDecimal(10.00));
        bgdSubVo2.setCjzj(new BigDecimal(1000.00));
        bgdSubVo2.setCjbz(null);
        bgdSubVo2.setRmbamt(new BigDecimal(1234567.98));
        bgdSubVo2.setUsdamt(new BigDecimal(67549.78));
        bgdSubVo2.setZmxz(null);
        bgdSubVo2.setTssbqnt(new BigDecimal(876));
        bgdSubVo2.setTssbrmbamt(new BigDecimal(239876));
        bgdSubVo2.setTssbusdamt(new BigDecimal(8764.23));
        bgdSubVo2.setDlsbqnt(new BigDecimal(876));
        bgdSubVo2.setDlsbrmbamt(new BigDecimal(67843.08));
        bgdSubVo2.setDlsbusdamt(new BigDecimal(7654));
        bgdSubVo2.setTysbqnt(BigDecimal.ZERO);
        bgdSubVo2.setTysbrmbamt(BigDecimal.ZERO);
        bgdSubVo2.setTysbusdamt(BigDecimal.ZERO);
        list.add(bgdSubVo);
        list.add(bgdSubVo2);
        return list;
    }


}
