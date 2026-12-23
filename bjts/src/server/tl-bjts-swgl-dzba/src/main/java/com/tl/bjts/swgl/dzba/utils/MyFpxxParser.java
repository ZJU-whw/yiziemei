package com.tl.bjts.swgl.dzba.utils;

/**
 * @author : likun
 * @description : 发票解析服务
 * @date : 2025/5/28 15:12
 */
public class MyFpxxParser {
    public MyFpxxParser() {
    }

    public static FpxxAo parser(String fpxx) {
        if (fpxx.trim().length() == 0) {
            return null;
        } else {
            FpxxAo ao = new FpxxAo();
            if (!fpxx.startsWith("全电发票") && !fpxx.startsWith("数电发票")) {
                if (fpxx.length() == 20 && !fpxx.startsWith("0") && !fpxx.startsWith("1")) {
                    ao.setFpdm("全电发票");
                    ao.setFphm(fpxx);
                } else {
                    String fpdm = fpxx.length() > 8 ? fpxx.substring(0, fpxx.length() - 8) : null;
                    String fphm = fpxx.length() > 8 ? fpxx.substring(fpxx.length() - 8) : fpxx;
                    ao.setFpdm(fpdm);
                    ao.setFphm(fphm);
                }
            } else {
                fpxx = fpxx.replace("全电发票", "").replace("数电发票", "");
                ao.setFpdm("全电发票");
                ao.setFphm(fpxx);
            }

            return ao;
        }
    }

    public static class FpxxAo {
        private String fpdm;
        private String fphm;

        public FpxxAo() {
        }

        public String getFpdm() {
            return this.fpdm;
        }

        public void setFpdm(String fpdm) {
            this.fpdm = fpdm;
        }

        public String getFphm() {
            return this.fphm;
        }

        public void setFphm(String fphm) {
            this.fphm = fphm;
        }

        public String toString() {
            return "FpxxAo [fpdm=" + this.fpdm + " fphm=" + this.fphm + "]";
        }
    }
}
