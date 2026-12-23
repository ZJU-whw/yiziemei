package com.tl.bjts.swgl.cxfw.utils;

import com.tl.bjts.swgl.cxfw.model.vo.collect.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @Author whg
 * @create 2023/6/13 14:40
 * @description：读取excel文档内容到对象中
 */
public class ReadExcelUtils {

    /**
     * 省市税务机关代码
     */
    private static final Map<String,String> MAP = new HashMap<String,String>() {{
        put("13301000000","杭州市");
        put("13302000000","宁波市");
        put("13303000000","温州市");
        put("13304000000","嘉兴市");
        put("13305000000","湖州市");
        put("13306000000","绍兴市");
        put("13307000000","金华市");
        put("13308000000","衢州市");
        put("13309000000","舟山市");
        put("13310000000","台州市");
        put("13311000000","丽水市");
    }};

    /**
     * 读取excel文件内容
     * @return
     */
    public static List read(String filepath,Class targetClass){
        List list = new ArrayList<>();
        File file = new File(filepath);
        try{
            InputStream is = new FileInputStream(file);
            list = ExcelUtil.readExcel(is, file.getName(), targetClass, true, false);
        }catch (Exception e){
            e.printStackTrace();
        }
        return list;
    }

    /*public static void main(String[] args) {
        String path = "C:\\Users\\whg\\Desktop\\态势感知\\抽取数据信息\\";
        String a = "A\\";
        String b = "B\\";
        String d = "D\\";
        String e = "E\\";
        String f = "F\\";*/
        //A_首页_下属税局
        /*String filepath = path + a + "A_首页_下属税局.xlsx";
        List<CollectASwInfo> list = read(filepath, CollectASwInfo.class);*/
        //A_首页_下属企业
        /*String filepath = path + a + "A_首页_下属企业.xlsx";
        List<CollectAQyInfo> list = read(filepath, CollectAQyInfo.class);*/
        //A_子屏_近三年地区
        /*String filepath = path + a + "A_子屏_近三年地区.xlsx";
        List<CollectAreaCktmsInfo> list = read(filepath, CollectAreaCktmsInfo.class);*/
        //A_子屏_生产企业
        /*String filepath = path + a + "A_子屏_生产企业.xlsx";
        List<CollectQyPmInfo> list = read(filepath, CollectQyPmInfo.class);*/
        //A_子屏_外贸企业
        /*String filepath = path + a + "A_子屏_外贸企业.xlsx";
        List<CollectQyPmInfo> list = read(filepath, CollectQyPmInfo.class);*/
        //A_子屏_分地区
        /*String filepath = path + a + "A_子屏_分地区.xlsx";
        List<CollectADqCkqkInfo> list = read(filepath, CollectADqCkqkInfo.class);*/
        //A_子屏_分大类
        /*String filepath = path + a + "A_子屏_分大类.xlsx";
        List<CollectADlCkqkInfo> list = read(filepath, CollectADlCkqkInfo.class);*/
        //A_子屏_分国别
        /*String filepath = path + a + "A_子屏_分国别.xlsx";
        List<CollectAGbCkqkInfo> list = read(filepath, CollectAGbCkqkInfo.class);*/
        //A_子屏_分口岸
        /*String filepath = path + a + "A_子屏_分口岸.xlsx";
        List<CollectAKaCkqkInfo> list = read(filepath, CollectAKaCkqkInfo.class);*/
        //A_子屏_分监管
        /*String filepath = path + a + "A_子屏_分监管.xlsx";
        List<CollectAJgCkqkInfo> list = read(filepath, CollectAJgCkqkInfo.class);*/

        //B_首页_即将逾期业务_税务
        /*String filepath = path + b + "B_首页_即将逾期业务_税务.xlsx";
        List<CollectSwJjyqInfo> list = read(filepath, CollectSwJjyqInfo.class);*/
        //B_首页_即将逾期函调_税务
        /*String filepath = path + b + "B_首页_即将逾期函调_税务.xlsx";
        List<CollectSwJjyqInfo> list = read(filepath, CollectSwJjyqInfo.class);*/
        //B_首页_即将逾期业务_企业
        /*String filepath = path + b + "B_首页_即将逾期业务_企业.xlsx";
        List<CollectQyJjyqYwInfo> list = read(filepath, CollectQyJjyqYwInfo.class);*/
        //B_首页_即将逾期函调_企业
        /*String filepath = path + b + "B_首页_即将逾期函调_企业.xlsx";
        List<CollectQyJjyqHdInfo> list = read(filepath, CollectQyJjyqHdInfo.class);*/
        //B_首页_平均办理天数
        /*String filepath = path + b + "B_首页_平均办理天数.xlsx";
        List<CollectPjblTsInfo> list = read(filepath, CollectPjblTsInfo.class);*/
        //B_子屏_平均办理天数
        /*String filepath = path + b + "B_子屏_平均办理天数.xlsx";
        List<CollectChPjblTsInfo> list = read(filepath, CollectChPjblTsInfo.class);*/

        //D_首页_三三智检
        /*String filepath = path + d + "D_首页_三三智检.xlsx";
        List<CollectSszjInfo> list = read(filepath, CollectSszjInfo.class);*/
        //D_首页_单证备案
        /*String filepath = path + d + "D_首页_单证备案.xlsx";
        List<CollectDzbaInfo> list = read(filepath, CollectDzbaInfo.class);*/
        //D_首页_函调
        /*String filepath = path + d + "D_首页_函调.xlsx";
        List<CollectDHdInfo> list = read(filepath, CollectDHdInfo.class);*/
        //D_首页_实地核查
        /*String filepath = path + d + "D_首页_实地核查.xlsx";
        List<CollectSdhcInfo> list = read(filepath, CollectSdhcInfo.class);*/
        //D_子屏_风险应对成效_税务
        /*String filepath = path + d + "D_子屏_风险应对成效_税务.xlsx";
        List<CollectChDFxydSwInfo> list = read(filepath, CollectChDFxydSwInfo.class);*/
        //D_子屏_风险应对成效_企业
        /*String filepath = path + d + "D_子屏_风险应对成效_企业.xlsx";
        List<CollectChDFxydQyInfo> list = read(filepath, CollectChDFxydQyInfo.class);*/
        //D_子屏_敏感商品
        /*String filepath = path + d + "D_子屏_敏感商品.xlsx";
        List<CollectChDMgspInfo> list = read(filepath, CollectChDMgspInfo.class);*/
        //D_子屏_异常增长
        /*String filepath = path + d + "D_子屏_异常增长.xlsx";
        List<CollectChDYczzInfo> list = read(filepath, CollectChDYczzInfo.class);*/
        //D_子屏_供货企业
        /*String filepath = path + d + "D_子屏_供货企业.xlsx";
        List<CollectChDGhqyInfo> list = read(filepath, CollectChDGhqyInfo.class);*/
        //D_子屏_出口商品
        /*String filepath = path + d + "D_子屏_出口商品.xlsx";
        List<CollectChDCkspInfo> list = read(filepath, CollectChDCkspInfo.class);*/

        //F_外综服_税务
        /*String filepath = path + f + "F_外综服_税务.xlsx";
        List<CollectFSwInfo> list = read(filepath, CollectFSwInfo.class);*/
        //F_外综服_企业
        /*String filepath = path + f + "F_外综服_企业.xlsx";
        List<CollectFQyInfo> list = read(filepath, CollectFQyInfo.class);*/
        //F_跨境电商9610_税务
        /*String filepath = path + f + "F_跨境电商9610_税务.xlsx";
        List<CollectFSwInfo> list = read(filepath, CollectFSwInfo.class);*/
        //F_跨境电商9610_企业
        /*String filepath = path + f + "F_跨境电商9610_企业.xlsx";
        List<CollectFQyInfo> list = read(filepath, CollectFQyInfo.class);*/
        //F_跨境电商9710_税务
        /*String filepath = path + f + "F_跨境电商9710_税务.xlsx";
        List<CollectFSwInfo> list = read(filepath, CollectFSwInfo.class);*/
        //F_跨境电商9710_企业
        /*String filepath = path + f + "F_跨境电商9710_企业.xlsx";
        List<CollectFQyInfo> list = read(filepath, CollectFQyInfo.class);*/
        //F_跨境电商9810_税务
        /*String filepath = path + f + "F_跨境电商9810_税务.xlsx";
        List<CollectFSwInfo> list = read(filepath, CollectFSwInfo.class);*/
    //}
}
