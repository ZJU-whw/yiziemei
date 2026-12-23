package com.tl.bjts.swgl.dzba.service.ddoc;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.*;
import com.tl.bjts.swgl.dzba.conf.AppProperties;
import com.tl.bjts.swgl.dzba.model.vo.inspect.pdf.InspectPDFMainVO;
import com.tl.bjts.swgl.dzba.model.vo.inspect.pdf.InspectPDFSubVO;
import com.tl.bjts.swgl.dzba.utils.TlUtils;
import com.tl.common.ext.utils.TlBeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/**
 * @描述: 生成pdf服务
 * @作者: likun
 * @时间: 2021/4/5 15:10
 */
@Service
public class PDFService {
    @Autowired
    AppProperties appProperties;

    /**
     * 生成核查税务事项通知书
     * @param mainVO 核查主表数据
     * @param subVOS 核查子表数据(出口货物报关单清单)
     * @throws Exception
     */
    public byte[] createPdfInspect(InspectPDFMainVO mainVO, List<InspectPDFSubVO> subVOS) throws Exception{
        List<PdfReader> pdfs = new ArrayList<>();
        String inspectPdfMain = appProperties.getInspectPdfMain();
        String inspectPdfSub = appProperties.getInspectPdfSub();

        //添加核查主表数据
        pdfs.add(getInspectPdfMain(mainVO,inspectPdfMain));
        //添加核查子表数据(出口货物报关单清单)
        pdfs.addAll(getInspectPdfSubs(subVOS,inspectPdfSub));

        ByteArrayOutputStream stream = null;
        PdfCopy copy = null;
        try{
            Document document = new Document();
            stream = new ByteArrayOutputStream();
            copy = new PdfCopy(document, stream);
            document.open();
            for (int k = 0; k < pdfs.size(); k++) {
                PdfReader pdfReader = pdfs.get(k);
                document.newPage();
                PdfImportedPage page = copy.getImportedPage(pdfReader, 1);
                copy.addPage(page);
            }
        }catch (Exception e){
            throw e;
        }finally {
            copy.close();
            stream.flush();
            stream.close();
        }
        return stream.toByteArray();
    }

    /**
     *
     * @param pdfMainVO  表格数据
     * @param fileName 模板文件
     * @return
     * @throws Exception
     */
    private PdfReader getInspectPdfMain(InspectPDFMainVO pdfMainVO, String fileName) throws Exception {
        PdfReader targetReder = new PdfReader(fileName);
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        PdfStamper ps = new PdfStamper(targetReder, bos);
        BaseFont bf = BaseFont.createFont("STSong-Light", "UniGB-UCS2-H", BaseFont.NOT_EMBEDDED); // set font
        ArrayList<BaseFont> fontList = new ArrayList<BaseFont>();
        fontList.add(bf);
        AcroFields pdfFields = ps.getAcroFields();
        pdfFields.setSubstitutionFonts(fontList);
        //模板中填充表格数据
        fileTableData(pdfFields, pdfMainVO);

        /* 必须要调用这个，否则文档不会生成的 */
        ps.setFormFlattening(true);
        ps.close();
        PdfReader ret = new PdfReader(bos.toByteArray());
        bos.close();
        return ret;
    }


    /**
     * 填充表格数据
     */
    private void fileTableData(AcroFields pdfFields, InspectPDFMainVO vo) throws IOException, DocumentException {
        Field[] zbfields = TlBeanUtils.getAllFields(vo);
        Field[] var2 = zbfields;
        int var3 = zbfields.length;
        for (int var4 = 0; var4 < var3; ++var4) {
            Field field = var2[var4];
            pdfFields.setField(field.getName(), getValue(vo, field));
        }
    }

    /**
     * 获取具体值 此处还需做一些特殊处理 如数字类型小数位截取 部分字段前后加括号等
     * 通过注解来实现 简单清晰
     * @param o
     * @param field
     * @return
     */
    private String getValue(Object o, Field field) {
        Object var1 = TlBeanUtils.getter(o, field.getName());
        if (var1 == null) {
            return "";
        }
        return var1.toString();
    }


    /**
     * 核查子表数据(出口货物报关单清单)
     * @param mxList  报关单明细信息
     * @return
     * @throws Exception
     */
    private   List<PdfReader> getInspectPdfSubs( List<InspectPDFSubVO> mxList,String fileName) throws Exception{
        List<PdfReader> var1 = new ArrayList<>();
        List<List<InspectPDFSubVO>> lists= TlUtils.split(mxList,30);
        for (List<InspectPDFSubVO> var2:lists) {
            var1.add(getInspectPdfSub(var2,fileName));
        }
        return var1;
    }

    /**
     *
     * @param mxList 报关单明细信息
     * @param fileName 要生产的PDF文件模板地址
     * @return
     * @throws Exception
     */
    private  PdfReader getInspectPdfSub( List<InspectPDFSubVO> mxList,String fileName) throws Exception {
        PdfReader targetReder = new PdfReader(fileName);
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        PdfStamper ps = new PdfStamper(targetReder, bos);
        BaseFont bf = BaseFont.createFont("STSong-Light",
                "UniGB-UCS2-H", BaseFont.NOT_EMBEDDED); // set font
        ArrayList<BaseFont> fontList = new ArrayList<BaseFont>();
        fontList.add(bf);
        AcroFields pdfFields = ps.getAcroFields();
        pdfFields.setSubstitutionFonts(fontList);

        fillOnePageListData(pdfFields, mxList);

           /* 必须要调用这个，否则文档不会生成的 */
        ps.setFormFlattening(true);
        ps.close();
        PdfReader var=new PdfReader(bos.toByteArray());
        bos.close();
        return var;
    }

    /**
     * 填充出库货物报关单数据
     */
    public  void fillOnePageListData(AcroFields pdfFields, List<InspectPDFSubVO> mxList)
            throws IOException, DocumentException {
        if (mxList == null || mxList.isEmpty()) {
            return;
        }
        for (int i = 0; i < mxList.size(); i++) {
            int k = i + 1;
            Field[] fields = TlBeanUtils.getAllFields(mxList.get(i));
            Field[] var2 = fields;
            int var3 = fields.length;
            for (int var4 = 0; var4 < var3; ++var4) {
                Field field = var2[var4];
                pdfFields.setField(field.getName() + k, getValue(mxList.get(i), field));
            }
        }
    }
}
