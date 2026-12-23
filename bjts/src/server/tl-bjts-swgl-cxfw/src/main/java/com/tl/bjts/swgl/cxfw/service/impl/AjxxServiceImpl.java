package com.tl.bjts.swgl.cxfw.service.impl;

import java.awt.Color;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.xwpf.usermodel.XWPFDocument;

import com.lowagie.text.Font;
import com.lowagie.text.pdf.BaseFont;
import fr.opensagres.poi.xwpf.converter.pdf.PdfConverter;
import fr.opensagres.poi.xwpf.converter.pdf.PdfOptions;
import fr.opensagres.xdocreport.itext.extension.font.IFontProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.tl.bjts.swgl.cxfw.dao.RcglAjxxcdMapper;
import com.tl.bjts.swgl.cxfw.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.cxfw.datasource.TargetDataSource;
import com.tl.bjts.swgl.cxfw.exception.BusinessException;
import com.tl.bjts.swgl.cxfw.model.domain.RcglAjxxcdModel;
import com.tl.bjts.swgl.cxfw.model.dto.ajxx.AjxxFlowDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ajxx.AjxxQueryDTO;
import com.tl.bjts.swgl.cxfw.model.dto.ajxx.AjxxSaveDTO;
import com.tl.bjts.swgl.cxfw.model.vo.ajxx.AjxxCdDetailVO;
import com.tl.bjts.swgl.cxfw.model.vo.ajxx.AjxxCdListVO;
import com.tl.bjts.swgl.cxfw.model.vo.ajxx.AjxxGxkListVO;
import com.tl.bjts.swgl.cxfw.conf.AppProperties;
import com.tl.bjts.swgl.cxfw.service.ajxx.AjxxService;
import com.tl.bjts.swgl.cxfw.service.ddoc.ALYunOssHandle;
import com.tl.bjts.swgl.cxfw.utils.TlConst;
import org.springframework.transaction.annotation.Transactional;

/**
 * 说明：案件信息共享库业务服务实现
 * 说明：数据源统一 TL_TSSH；目标状态由后端按接口功能赋值；流转做层级+状态+归属三重校验
 * 说明：附件走阿里云 OSS 存路径；上传的 Word(.docx) 统一转 PDF 存储，已是 PDF 的原样存储
 * 作者：Mamf
 * 日期：2026-11-27
 */
@Service
public class AjxxServiceImpl implements AjxxService {

    private static final Logger LOGGER = LoggerFactory.getLogger(AjxxServiceImpl.class);

    /** 骗税手法字典 AJ_PSSF：code → 名称（值少且固定，服务层直接映射，兼容多值逗号串） */
    private static final Map<String, String> PSSF_MAP = new HashMap<String, String>();
    static {
        PSSF_MAP.put("1", "买单配票");
        PSSF_MAP.put("2", "低值高报");
        PSSF_MAP.put("3", "道具循环");
        PSSF_MAP.put("4", "伪报商品编码");
        PSSF_MAP.put("5", "其他手法");
    }

    /** 附件 OSS 存储目录前缀 */
    private static final String OSS_DIR = "cxfw/ajxxcd/pxbg/";

    /** 内嵌中文字体文件名（resources/fonts/ 下），按优先级依次尝试 */
    private static final String[] FONT_FILE_NAMES = { "STSONG.TTF" };
    /** 缓存的中文字体 BaseFont（iText Font/BaseFont 加载后不可变，进程内复用） */
    private static volatile BaseFont cachedBaseFont = null;
    /** 字体是否已尝试加载（避免每次上传重复探测） */
    private static volatile boolean fontLoadAttempted = false;

    @Resource
    private RcglAjxxcdMapper ajxxcdMapper;

    @Resource
    private ALYunOssHandle alYunOssHandle;

    @Resource
    private AppProperties appProperties;

    // ==================== 查询 ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AjxxCdListVO> queryCdList(AjxxQueryDTO dto) {
        return ajxxcdMapper.queryCdList(dto);
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public List<AjxxGxkListVO> queryGxkList(AjxxQueryDTO dto) {
        List<AjxxGxkListVO> list = ajxxcdMapper.queryGxkList(dto);
        if (list != null) {
            for (AjxxGxkListVO vo : list) {
                vo.setPssfMc(translatePssf(vo.getPssf()));
            }
        }
        return list;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public AjxxCdDetailVO detail(String jcajxxuuid, String qxdm) {
        AjxxCdDetailVO vo = ajxxcdMapper.selectDetail(jcajxxuuid, qxdm);
        if (vo == null) {
            throw new BusinessException("传递单不存在或已删除");
        }
        vo.setPssfMc(translatePssf(vo.getPssf()));
        return vo;
    }

    // ==================== 流转 ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public int save(AjxxSaveDTO dto) {
        RcglAjxxcdModel m = loadForEdit(dto.getJcajxxuuid(), dto.getQxdm());
        checkStatus(m, TlConst.AJXXZT_INIT, TlConst.AJXXZT_QXJ_EDIT, TlConst.AJXXZT_DSJ_RETURN);
        return checkConflict(ajxxcdMapper.updateSupplement(dto, TlConst.AJXXZT_QXJ_EDIT, m.getAjxxzt()));
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public int submit(AjxxSaveDTO dto) {
        RcglAjxxcdModel m = loadForEdit(dto.getJcajxxuuid(), dto.getQxdm());
        checkStatus(m, TlConst.AJXXZT_INIT, TlConst.AJXXZT_QXJ_EDIT, TlConst.AJXXZT_DSJ_RETURN);
        if (StringUtils.isBlank(dto.getSpdm())) {
            throw new BusinessException("【商品代码】不能为空");
        }
        if (StringUtils.isBlank(dto.getSpmc())) {
            throw new BusinessException("【商品名称】不能为空");
        }
        if (StringUtils.isBlank(dto.getPssf())) {
            throw new BusinessException("【骗税手法】不能为空");
        }
        if (containsPssfOther(dto.getPssf()) && StringUtils.isBlank(dto.getQtsf())) {
            throw new BusinessException("骗税手法含“其他手法”时【其他手法】不能为空");
        }
        if (StringUtils.isBlank(m.getAjpxbg())) {
            throw new BusinessException("请上传【案件剖析报告】后再上报");
        }
        return checkConflict(ajxxcdMapper.updateSupplement(dto, TlConst.AJXXZT_QXJ_SUBMIT, m.getAjxxzt()));
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public int dsjReturn(AjxxFlowDTO dto) {
        RcglAjxxcdModel m = loadForCity(dto.getJcajxxuuid(), dto.getQxdm());
        checkStatus(m, TlConst.AJXXZT_QXJ_SUBMIT, TlConst.AJXXZT_SJ_RETURN);
        if (StringUtils.isBlank(dto.getShyj())) {
            throw new BusinessException("回退时【审核意见】不能为空");
        }
        return checkConflict(ajxxcdMapper.updateAudit(dto, TlConst.AJXXZT_DSJ_RETURN, m.getAjxxzt()));
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public int dsjSubmit(AjxxFlowDTO dto) {
        RcglAjxxcdModel m = loadForCity(dto.getJcajxxuuid(), dto.getQxdm());
        checkStatus(m, TlConst.AJXXZT_QXJ_SUBMIT, TlConst.AJXXZT_SJ_RETURN);
        return checkConflict(ajxxcdMapper.updateAudit(dto, TlConst.AJXXZT_DSJ_PASS, m.getAjxxzt()));
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public int sjReturn(AjxxFlowDTO dto) {
        RcglAjxxcdModel m = loadForProvince(dto.getJcajxxuuid(), dto.getQxdm());
        checkStatus(m, TlConst.AJXXZT_DSJ_PASS);
        if (StringUtils.isBlank(dto.getFhyj())) {
            throw new BusinessException("回退时【复核意见】不能为空");
        }
        return checkConflict(ajxxcdMapper.updateReview(dto, TlConst.AJXXZT_SJ_RETURN, m.getAjxxzt()));
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public int sjConfirm(AjxxFlowDTO dto) {
        RcglAjxxcdModel m = loadForProvince(dto.getJcajxxuuid(), dto.getQxdm());
        checkStatus(m, TlConst.AJXXZT_DSJ_PASS);
        return checkConflict(ajxxcdMapper.updateReview(dto, TlConst.AJXXZT_SJ_CONFIRM, m.getAjxxzt()));
    }

    // ==================== 附件 ====================

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public String uploadAttach(String jcajxxuuid, byte[] data, String originalName, String qxdm, String czrDm) {
        if (data == null || data.length == 0) {
            throw new BusinessException("上传的文件为空");
        }
        RcglAjxxcdModel m = loadForEdit(jcajxxuuid, qxdm);
        checkStatus(m, TlConst.AJXXZT_INIT, TlConst.AJXXZT_QXJ_EDIT, TlConst.AJXXZT_DSJ_RETURN);
        byte[] out = convertWordToPdf(data, originalName);
        String key = OSS_DIR + jcajxxuuid + "/" + System.currentTimeMillis() + "_" + pdfBaseName(originalName);
        alYunOssHandle.putObject(key, out);
        ajxxcdMapper.updateAttach(jcajxxuuid, key);
        return key;
    }

    /**
     * 查看案件剖析报告：从 OSS 读取 PDF 字节流
     * 说明：库中只存对象路径，实际文件内容在 OSS，这里读出后由调用方写入响应流
     */
    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    public byte[] viewAttach(String jcajxxuuid) {
        RcglAjxxcdModel m = ajxxcdMapper.selectById(jcajxxuuid);
        if (m == null) {
            throw new BusinessException("传递单不存在或已删除");
        }
        if (StringUtils.isBlank(m.getAjpxbg())) {
            throw new BusinessException("该案件尚未上传案件剖析报告");
        }
        byte[] data = alYunOssHandle.getYunData(appProperties.getAlossBucketName(), m.getAjpxbg());
        if (data == null || data.length == 0) {
            throw new BusinessException("案件剖析报告读取失败，请联系上传人重新上传");
        }
        return data;
    }

    @Override
    @TargetDataSource(name = MultipleDataSourceHolder.TLTSSH)
    @Transactional
    public void deleteAttach(String jcajxxuuid, String qxdm) {
        RcglAjxxcdModel m = loadForEdit(jcajxxuuid, qxdm);
        checkStatus(m, TlConst.AJXXZT_INIT, TlConst.AJXXZT_QXJ_EDIT, TlConst.AJXXZT_DSJ_RETURN);
        if (StringUtils.isNotBlank(m.getAjpxbg())) {
            try {
                ajxxcdMapper.clearAttach(jcajxxuuid);
                alYunOssHandle.deleteObject(appProperties.getAlossBucketName(), m.getAjpxbg());
            } catch (Exception e) {
                LOGGER.error("删除案件剖析报告OSS对象失败:{}", e.toString());
            }
        }
    }

    // ==================== 校验/工具 ====================

    /** 层级：3=省局，5=地市局，>5=基层（区县局） */
    private int levelOf(String qxdm) {
        return qxdm == null ? 0 : qxdm.trim().length();
    }

    private RcglAjxxcdModel requireExists(String uuid) {
        RcglAjxxcdModel m = ajxxcdMapper.selectById(uuid);
        if (m == null) {
            throw new BusinessException("传递单不存在或已删除");
        }
        return m;
    }

    private void checkOwnership(RcglAjxxcdModel m, String qxdm) {
        if (StringUtils.isBlank(qxdm) || m.getTsswjgDm() == null || !m.getTsswjgDm().startsWith(qxdm)) {
            throw new BusinessException("无权操作该案件（越权）");
        }
    }

    /** 区县局编辑：层级为基层 + 归属 + 存在 */
    private RcglAjxxcdModel loadForEdit(String uuid, String qxdm) {
        RcglAjxxcdModel m = requireExists(uuid);
        checkOwnership(m, qxdm);
        if (levelOf(qxdm) <= 5) {
            throw new BusinessException("仅区县局可执行该操作");
        }
        return m;
    }

    /** 地市局审核：层级为市局 + 归属 + 存在 */
    private RcglAjxxcdModel loadForCity(String uuid, String qxdm) {
        RcglAjxxcdModel m = requireExists(uuid);
        checkOwnership(m, qxdm);
        if (levelOf(qxdm) != 5) {
            throw new BusinessException("仅地市局可执行该操作");
        }
        return m;
    }

    /** 省局复核：层级为省局 + 存在（省局可见全省，不校验机关归属） */
    private RcglAjxxcdModel loadForProvince(String uuid, String qxdm) {
        RcglAjxxcdModel m = requireExists(uuid);
        if (levelOf(qxdm) != 3) {
            throw new BusinessException("仅省局可执行该操作");
        }
        return m;
    }

    private void checkStatus(RcglAjxxcdModel m, String... allow) {
        String cur = m.getAjxxzt();
        for (String a : allow) {
            if (a.equals(cur)) {
                return;
            }
        }
        throw new BusinessException("当前状态不允许该操作");
    }

    /** CAS 并发保护：UPDATE 影响行数为0 说明读取后状态已被他人变更 */
    private int checkConflict(int rows) {
        if (rows == 0) {
            throw new BusinessException("案件状态已变更，请刷新后重试");
        }
        return rows;
    }

    private boolean containsPssfOther(String pssf) {
        if (StringUtils.isBlank(pssf)) {
            return false;
        }
        for (String c : pssf.split(",")) {
            if (TlConst.PSSF_OTHER.equals(c.trim())) {
                return true;
            }
        }
        return false;
    }

    /** 骗税手法 code 逗号串 → 名称串（顿号连接） */
    private String translatePssf(String codes) {
        if (StringUtils.isBlank(codes)) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String c : codes.split(",")) {
            String name = PSSF_MAP.get(c.trim());
            if (name == null) {
                continue;
            }
            if (sb.length() > 0) {
                sb.append("、");
            }
            sb.append(name);
        }
        return sb.length() == 0 ? null : sb.toString();
    }

    /**
     * 统一生成 PDF：
     * 1) 企业上传的就是 PDF —— 原样返回，不转换；
     * 2) Word(.docx) —— 通过 xdocreport 转成 PDF 字节流；
     * 3) 旧版二进制 .doc —— 当前 API 不支持，提示另存为 .docx 或导出 PDF；
     * 4) 其它格式 —— 拒绝。
     */
    private byte[] convertWordToPdf(byte[] data, String originalName) {
        String ext = extensionOf(originalName);
        if ("pdf".equals(ext)) {
            return data;
        }
        if ("doc".equals(ext)) {
            throw new BusinessException("暂不支持 .doc（旧版 Word）格式，请将案件剖析报告另存为 .docx 或导出为 PDF 后再上传");
        }
        if (!"docx".equals(ext)) {
            throw new BusinessException("案件剖析报告仅支持 Word(.docx) 或 PDF(.pdf) 格式");
        }
        try (InputStream is = new ByteArrayInputStream(data);
             ByteArrayOutputStream os = new ByteArrayOutputStream()) {
            XWPFDocument document = new XWPFDocument(is);
            PdfOptions options = PdfOptions.create();
            registerChineseFont(options);
            PdfConverter.getInstance().convert(document, os, options);
            document.close();
            return os.toByteArray();
        } catch (BusinessException be) {
            throw be;
        } catch (Exception e) {
            LOGGER.error("案件剖析报告 Word 转 PDF 失败，originalName={}", originalName, e);
            throw new BusinessException("Word 转 PDF 失败，请检查文件是否损坏，或将其导出为 PDF 后再上传");
        }
    }

    /** 为 PdfOptions 注册中文字体提供器（兼容 Linux 无系统字体环境） */
    private void registerChineseFont(PdfOptions options) {
        final BaseFont baseFont = loadChineseBaseFont();
        if (baseFont == null) {
            LOGGER.warn("未找到可用的中文字体，PDF 中文字符可能无法正常显示");
            return;
        }
        options.fontEncoding(BaseFont.IDENTITY_H);
        options.fontProvider(new IFontProvider() {
            @Override
            public Font getFont(String familyName, String encoding, float size, int style, Color color) {
                return new Font(baseFont, size, style, color);
            }
        });
    }

    /** 懒加载中文字体 BaseFont（双重检查，进程内只加载一次） */
    private BaseFont loadChineseBaseFont() {
        if (fontLoadAttempted) {
            return cachedBaseFont;
        }
        synchronized (AjxxServiceImpl.class) {
            if (fontLoadAttempted) {
                return cachedBaseFont;
            }
            cachedBaseFont = doLoadChineseBaseFont();
            fontLoadAttempted = true;
            return cachedBaseFont;
        }
    }

    /** 按优先级加载：项目内嵌字体 → Linux 系统字体 → Windows 系统字体（本地调试） */
    private BaseFont doLoadChineseBaseFont() {
        // 1. 内嵌字体（复制到临时文件后加载，兼容 classpath 资源）
        for (String fontFileName : FONT_FILE_NAMES) {
            String resourcePath = "/fonts/" + fontFileName;
            try (InputStream is = getClass().getResourceAsStream(resourcePath)) {
                if (is == null) {
                    continue;
                }
                File tmp = File.createTempFile("cxfw_font_", ".ttf");
                tmp.deleteOnExit();
                try (FileOutputStream fos = new FileOutputStream(tmp)) {
                    byte[] buf = new byte[4096];
                    int len;
                    while ((len = is.read(buf)) > 0) {
                        fos.write(buf, 0, len);
                    }
                }
                BaseFont baseFont = BaseFont.createFont(tmp.getAbsolutePath(), BaseFont.IDENTITY_H, BaseFont.EMBEDDED);
                LOGGER.info("成功加载内嵌中文字体：{}", resourcePath);
                return baseFont;
            } catch (Exception e) {
                LOGGER.debug("内嵌字体 {} 加载失败：{}", fontFileName, e.getMessage());
            }
        }

        // 2. Linux 系统常见中文字体
        String[] linuxFontPaths = {
                "/usr/share/fonts/truetype/simsun.ttf",
                "/usr/share/fonts/chinese/simsun.ttf",
                "/usr/share/fonts/truetype/wqy/wqy-zenhei.ttc",
                "/usr/share/fonts/wqy/wqy-zenhei/wqy-zenhei.ttc",
                "/usr/share/fonts/truetype/droid/DroidSansFallbackFull.ttf"
        };
        BaseFont bf = tryCreateFont(linuxFontPaths);
        if (bf != null) {
            return bf;
        }

        // 3. Windows 系统字体（仅本地开发调试）
        String[] windowsFontPaths = {
                "C:/Windows/Fonts/simsun.ttc",
                "C:/Windows/Fonts/simhei.ttf",
                "C:/Windows/Fonts/msyh.ttf"
        };
        return tryCreateFont(windowsFontPaths);
    }

    private BaseFont tryCreateFont(String[] paths) {
        for (String path : paths) {
            try {
                if (new File(path).exists()) {
                    BaseFont baseFont = BaseFont.createFont(path, BaseFont.IDENTITY_H, BaseFont.NOT_EMBEDDED);
                    LOGGER.info("成功加载系统字体：{}", path);
                    return baseFont;
                }
            } catch (Exception e) {
                LOGGER.debug("系统字体 {} 加载失败：{}", path, e.getMessage());
            }
        }
        return null;
    }

    /** 取小写扩展名（不含点），无扩展名返回空串 */
    private String extensionOf(String name) {
        if (StringUtils.isBlank(name)) {
            return "";
        }
        int i = name.lastIndexOf('.');
        return i < 0 ? "" : name.substring(i + 1).toLowerCase();
    }

    /** 去掉原扩展名后清洗文件名，统一以 .pdf 结尾 */
    private String pdfBaseName(String name) {
        String base = name;
        if (base != null) {
            int i = base.lastIndexOf('.');
            if (i > 0) {
                base = base.substring(0, i);
            }
        }
        return sanitizeFileName(base) + ".pdf";
    }

    private String sanitizeFileName(String name) {
        if (StringUtils.isBlank(name)) {
            return "file";
        }
        return name.replaceAll("[\\\\/:*?\"<>|\\s]+", "_");
    }
}
