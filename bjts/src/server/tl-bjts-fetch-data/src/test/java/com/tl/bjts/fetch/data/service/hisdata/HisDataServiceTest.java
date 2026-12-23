package com.tl.bjts.fetch.data.service.hisdata;

import com.tl.bjts.fetch.data.dao.FpMapper;
import com.tl.bjts.fetch.data.utils.GZipUitl;
import org.apache.commons.codec.binary.Base64;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.util.HashMap;
import java.util.Map;

/**
 * Created by THINK on 2019/5/30.
 */
@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest
public class HisDataServiceTest {
    @Autowired
    HisDataMxService hisDataMxService;

    @Autowired
    FpMapper fpMapper;
    @Test
    public void getITEList() throws Exception {
        Map p=new HashMap();
        p.put("lcslid","4AB80BFBCB410092E053501033864A0A");
        p.put("sbbdm","301001011");
        p.put("offset",0);
        p.put("size",20);
        p.put("namespace","sbMszlBothCkbnsksbbMapper");
//        hisDataService.getITEList(p);
        fpMapper.selectFpMainDzxxcxb(p);
    }

    @Test
    public void testHisDataDownload() throws Exception {
        // 生产免抵退
        String base64StrSc = "H4sIAAAAAAAAAOWaXW/TVhjHv4uvdpEenee8n971Jb3kZpp2MU2IJJDgJqjUQUARUifoGC0vFzDY2GDThDTGNrRJG0yl2qfBCVztK+w5TkjcOo7bbMbyFlWq/fj45G/75+flPLnkdU/U2iePneic9Oa9+mo3OB7Ujnca3eP11c4Fr+IFtfWzeIRRxuconwOOtvbpoOvNf3TJO3fudAMPrqgFXRW8ughUUGpVlUouKV0S1iwvSqvdKfWgHY2t8pVFzauSrnC+Yrnk3CxbvmSrCytL2iwoHNvwL7S8eaAAnFOg+BFK4/czQDnBWzWURercUI9GH3BfVF89teZMjAsuheGRqdZsOBtHfXgqo1JYTrnVeJKMBqyfhcG0bA7wT0TGYG25g1YjKTAcibZW0283znfqaA1v/zIY1PbmtaAVr3OxfcL35rk0quKtd2rRHpNSAGG24m0EbiTwitcdbWy0/NapNdzD0/2236wF/mrb36j7gd+MjM0zTb8TXKy3h/v4XIJao7PRaqwGJ0cW3OKcUcI1CvJbtY1OpPuD95edQn9jpModbDm9wAiTTvK+PZzqzMX43W2vr0czuedAzwe1oEsH1gQRF5pJWzcIzvvN5Q4MZ+DG3UU3A15e0DibNNdazWAturuv/7wTXtsNt7/p37r2194jron8sP/g6qvdx+6S8BJxzDHvcmUSgrJABCkkENTyAIIwQBDwkAKcZHjOAQT5fgRBiQSCr/54OkJQALARg0pqy8YQCmUU5USyvClU1IIhQqViOBRWHg77d3/vf/qkd+9+NnaqSOzYDNixbOwEE0nPF8cOpxl7Pup2Rp4PuMK3Nm/kmNaaaJPu+CJR5QEuvPei9+hpeHu7/+vLV3t74ZdPwq0X2fDpIuHjM8DHD+XzLLUHw+7NK+HWzog/hnF8BCAwae2YQGM1V4SbvBEEUEoSzVMZHOoqEYR3Pul/9cw9gN71zfCz+69/+96ZHlwNt55ns2iKZFEkWVSpLAK+NjA5/lJ9ZBY5VSMUJeWxAIzZl6BE5B5/hZI2gikFxIGq/wuHtkgOZZJDk8YhU1ork5IHyqMFZBULyOhpYwEZNRhLdN4MSqUUUVNSwEhUiRicLSAvFAmfSsJnU+HTVlqWAt+BOjirCAFjzDgdBEs1iXlBxjQGQkJ57jmhlYITNaUafiutPBgeoRBZLBK9CUswNDX+Wmb0RPRgjpmjocesGNe/wgDoWPjFApgzArkXI0JSYwikVyNDYSPsGCUGRti93SsndktFYmdmwC5Z/yawEzh86sofQKz6EDxefKCrU7lHW6w9BNHp0XYgqkS8vbzWv/6Dy/Buvui//LzyZnPT/ettfxHe/jabweUiGbQzMJgsg5MMHiXl08Bjjk+CEII44Tmv+ymjiU6vOwaqykPhjDlftcjeB03Sl9n7+DdyvnjvA1mNuUBprWXE5F71am0xq0zP9gaq/pOp3kqRxCVbHdnETVxz3k/cIfxdLNET8TRP6HfQahPCRKlkaoonygTbbK7OYVIceMlmRzZ4E9ebE64ue71ZjqsMaU1sdcWVtkzlvroiOUn3dJGiErH3T5b3HIPFIZhseWQjKA7h+yRDBGE6giaW7omY/8NzLQGRe7KHJa6x6bmeKJX/e/PwUfjsef/uk/7ew/7uj72vd3G7d3+n993P2QiyIhFMdjrMvq4bY3xQbuCMrvBIS/joQQSBTy15ZQw/Bcq1eEcEYuw27+B3BppKRjikMzjUVR4MMeHrX3H0YSTu3Xgc3trB7ffCG1u9nZ+yOeRFcpjsdGRzOCkNpEcsPGSs7AXFZazV4VZFkBCTf+sXXxb0hukReSisRCAeuviAQn/ql2xxZFM3KQdMUpedA457HELHl5kxzBORe3dDCJjW24gklYe3Q+eAH1/+G8hfoiarKgAA";

        String base64StrWmCkmx = "H4sIAAAAAAAAAM3XzUsbQRQA8P9lz5q+N/Nmdie3WnMtvfRUiiTZfBg3EN2IFhEEEYtt0UoRWnqxH/TSFopQA5b+NW6i/0XfbjRfG1eD0OwessmbN7uz88vLTDasZr7glR7n6yUraxWXmv6CX1io86m4VF+3Ziy/sLLMLQKEmAU9Cw7HvEW/aWWfbVirq4suN+YgN2dsNDKHAjCnc6CkAnhExplHnMuFXYq+F+WqsjZuCXRJg0tloLyNAt2iU7JJYLFMnOvW1qtWFgFRSiDgg4yRWhjBw/GvRwOKUytetfcRAMNcfkFuKS4VKm7YKPlC3QR0UElh7OuElWXsPZmaFSIKlhtRJwVIgkwU8j0rK6SK3jbm69xMAmR4MwOcUK3UPHetXuR48GY72HnFsfoLL1+zsoaUndEqnMVqxW9EOZ13pw+CryfBn/3O373Oh5/nrb2L48/RTDfC9u7o/EI4BxZ0j3Bo3kocYr0yHAvH69cqvhtGo9lz0PDEdLtHQ7+KIjqSo03fX6tV5uvYbwnvZ23OjMOVU8cVI7jCOF3c6EJowqSxuBjHVT1cRO46wCuNoPBKybhCC3CGaM9bW+3vx+2tb8Hx2/bR+8svB8HOabKsSYcspUFW3CYrJpYlzpoY1qDS93V10uGqpu4qkypWGq313StW9ytWIdoTw0oiFPeVtdMhq6cuS6OyguhKll9M9LDjZNGOy1J/ocUBVi0wGtcw6/nZ774p98+I0QWWF9cnT++wsCKkA9OeOqYawVS8JEYJfHLINoQ3YKo4puyXKYnBKuVS11KMcnZ+nQxwCiUzanjHdHn4snO2G7S2kwsT02HpTN1Sx3fA3cJUZGxS7HmDpYxb2j1LxV+E4dLk4sSk0uTZA50xw2tp+2j3YruVLEnpkDRpkBS3SY7bFN0mqeTEkkZnwp/mCSVVOiQfTl3Sji2W3LG7WCIag3T3mlTQ/30FpWGQElFdTdvgNmj/9cDmVgENMV58+hj8OEhm1OlgnJs6o5O4m9U23fD/E8bseZw07Gblf5d9vvkPo2xwLXQSAAA=";
        String base64StrWmJhmx = "H4sIAAAAAAAAAO2aW2sbRxSA/8s+29Nz5j5+80VtKTSUQhtKKMGWZCmyVGSvQoxDIGBCStqQtJRAS1/cC31pCyXQGFL6ayzL+Rc9s5J1iXdXW8vyCqF9kTRzdvbMmU/nJt0PWptb9fKNzUY5WAmKO63wdrh1u0EvtWpjP1gKwq29XZrhwPky6GWwNFa/E7aClVv3g7t375RosgCFNWfQiQKuAxZ0AZRQAOvS2Q3EtYK/pRjWI1m1rV2pDLqsoSS3QW4a5Fgq2rKRHIvbkmRLtf1qsIKAKARIoEs6JzR33KvTLNIqABjp5gUD6F6cRir1ak9ZIAXQD2NP9oAmPqU3tWrzwAvR2sBRogCu6FHcKprcaQ7tVi1zr05xJ2xuNGhUchB+SQfRs6uVsNnwynS+e/VO+9eX7X+edf590vnhz5PjJ2dHP5NMtVKrl+5FMu2nh+1HX/n76sEKF4r0CGtkcg1oNHNuKTgI/RSKpaA1eEMSxnLBAP2n8F6tstFAWi6yjI325427txcp2BtFtKI7euHk9iujY85rVKuEpd3B7U5Fi4bhbt+U3rLV7S/CPdq1f7zzogqEUkahEugKkZ1ajbB5UN+PdImOo1jd8ma/ETxYioNlIzdYUMfDwsfCQgKOTsRdhAXdMCzCcYnd4xlC5eT44envR6cPf2sffXP64vs3vzxvP3qVQooy4M5RsdpIzWQKKkSxMQzk7LFCotpxYcl45r1LsVLIjxUzGSsSrosVhCFWNDJt01lxDPg8svJufqyoRFZ4JlbweliRtPYgBFktmE0LQQ45EzMYgiZGxX+H80JFxqMisoYgHYMKTsGtgOiHINqzNIxjMipOK85wHiMQx/xQSUhtM6MiF6hcKyo8P1TEhKjEVEELVKaIisgPFRuPikxBBV2EipSWo4upgQQMo6LJZ8oLqFC5TKXyR5/Elcknr//uAeJx6OLBrQDmUugQ2s5cIsu9KJcfrvLCzQ/WPo4k/j8cMr9uCsbDoVL9iEBvIE7FB4hxiawG0IK/Dcebb7/svH7cPj4c5aLz18seFyi56ZPh6ElMqRQ0rDLMqdlioysqiA065/eNtJdiQ+XHRkJBrMfGGCGlFg7jCuKRGEOOw6dbb7Fx+uLx2eFxksMgD9zvqklhhGZaJoOhtFXM6FkEAwkMu7ouP3M3LwWGzg+MhK5aVjAgrqs2MRgClejXuj7FYTol0wDfQTPzyIXJjwuXyMWYrkiPCzsNLij29PtlUtIWos5posMwPpLMJRg2PzASUtDMYJjpOAxuBw6DG85MChiOkiIm5zKSuPxqE5gMjOmkGLyfYChFUUSkdExxTn3Fan5IJFQkJkNnwwCV6DFIjP6+qxHVuSUHSJz99GP7j+ejSLSffX2edYLSgyjCnTVMp5SqSlnLfOdjBskQpL2iigwv18hYyy+KJHTSbdae19gosuh5XWnPK8c/iST8PpcZlbGZ6AKVK0Ulv7+IQEInPTMqcR2wBSpXgsrnD/4DDN9NVLgmAAA=";
        byte[]  zipBytes = Base64.decodeBase64(base64StrWmJhmx);
        String jsonStr = GZipUitl.uncompressToString(zipBytes, "UTF-8");
        System.out.println(jsonStr);

    }

}