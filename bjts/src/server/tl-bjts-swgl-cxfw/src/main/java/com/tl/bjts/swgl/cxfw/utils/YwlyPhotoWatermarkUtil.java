package com.tl.bjts.swgl.cxfw.utils;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

import javax.imageio.ImageIO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 说明：证件照片水印处理工具
 * 说明：全图斜向平铺半透明文字水印；加水印失败时返回 null，由调用方决定降级策略
 * 说明：中文水印使用项目内嵌字体（resources/fonts/STSONG.TTF），避免服务器无中文字体时显示方块
 * 作者：Mamf
 * 日期：2026-11-10
 */
public class YwlyPhotoWatermarkUtil {

    private static final Logger LOGGER = LoggerFactory.getLogger(YwlyPhotoWatermarkUtil.class);

    /** 水印文字透明度 */
    private static final float ALPHA = 0.30F;

    /** 水印旋转角度（度） */
    private static final double ROTATE = -30D;

    /** 水印字体最小字号 */
    private static final int MIN_FONT_SIZE = 14;

    /** 水印字体最大字号 */
    private static final int MAX_FONT_SIZE = 40;

    /** 内嵌中文字体在 classpath 中的路径（与 PDF 内嵌字体同源，STSONG.TTF） */
    private static final String EMBEDDED_FONT_RESOURCE = "/fonts/STSONG.TTF";

    /** 缓存的 AWT 中文字体（java.awt.Font 加载后不可变，进程内复用） */
    private static volatile Font cachedChineseFont = null;

    /** 字体是否已尝试加载（避免每次上传重复探测） */
    private static volatile boolean fontLoadAttempted = false;

    private YwlyPhotoWatermarkUtil() {
    }

    /**
     * 添加文字水印
     *
     * @param data   原始图片字节
     * @param format 图片格式，jpg / png
     * @param text   水印文案
     * @return 加水印后的图片字节；处理失败返回 null
     */
    public static byte[] addWatermark(byte[] data, String format, String text) {
        if (data == null || data.length == 0 || text == null || text.trim().isEmpty()) {
            return null;
        }
        String imageFormat = "png".equalsIgnoreCase(format) ? "png" : "jpg";
        try {
            BufferedImage source = ImageIO.read(new ByteArrayInputStream(data));
            if (source == null) {
                LOGGER.warn("【证件照片】图片内容无法识别，跳过加水印");
                return null;
            }
            BufferedImage target = drawWatermark(source, text.trim());
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            if (!ImageIO.write(target, imageFormat, out)) {
                LOGGER.warn("【证件照片】不支持的图片格式：{}", imageFormat);
                return null;
            }
            return out.toByteArray();
        } catch (Exception e) {
            // 服务端可能缺少字体或图形环境异常，水印失败不阻断上传流程
            LOGGER.warn("【证件照片】加水印失败", e);
            return null;
        }
    }

    /**
     * 全图斜向平铺文字水印
     */
    private static BufferedImage drawWatermark(BufferedImage source, String text) {
        int width = source.getWidth();
        int height = source.getHeight();
        int imageType = source.getType() == BufferedImage.TYPE_CUSTOM
                ? BufferedImage.TYPE_INT_RGB : source.getType();

        BufferedImage target = new BufferedImage(width, height, imageType);
        Graphics2D graphics = target.createGraphics();
        try {
            graphics.drawImage(source, 0, 0, null);
            graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int fontSize = width / 38;
            if (fontSize < MIN_FONT_SIZE) {
                fontSize = MIN_FONT_SIZE;
            }
            if (fontSize > MAX_FONT_SIZE) {
                fontSize = MAX_FONT_SIZE;
            }
            graphics.setFont(resolveFont(text, fontSize));
            graphics.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, ALPHA));
            graphics.setColor(Color.BLACK);

            int textWidth = graphics.getFontMetrics().stringWidth(text);
            // 平铺步长：横向留出约三个字符间距，纵向按字号倍增，保证整图覆盖且不显拥挤
            int stepX = textWidth + fontSize * 3;
            int stepY = fontSize * 4;

            // 以图片中心旋转，平铺范围按对角线放大，确保旋转后四角也被覆盖（超出部分被画布裁切）
            double diagonal = Math.sqrt((double) width * width + (double) height * height);
            int startX = (int) Math.floor((width - diagonal) / 2.0);
            int endX = (int) Math.ceil((width + diagonal) / 2.0);
            int startY = (int) Math.floor((height - diagonal) / 2.0);
            int endY = (int) Math.ceil((height + diagonal) / 2.0);

            graphics.rotate(Math.toRadians(ROTATE), width / 2.0, height / 2.0);

            int row = 0;
            for (int y = startY; y <= endY; y += stepY) {
                // 相邻行横向错开半个步长，避免纵向对齐成列
                int offsetX = (row % 2 == 0) ? 0 : stepX / 2;
                for (int x = startX + offsetX; x <= endX; x += stepX) {
                    graphics.drawString(text, x, y);
                }
                row++;
            }
        } finally {
            graphics.dispose();
        }
        return target;
    }

    /**
     * 取能显示水印文案的字体
     * 优先用内嵌中文字体（与 PDF 内嵌字体同源），字体缺失或缺字时回退系统逻辑字体
     */
    private static Font resolveFont(String text, int fontSize) {
        Font embedded = loadChineseFont();
        if (embedded != null) {
            Font derived = embedded.deriveFont(Font.PLAIN, (float) fontSize);
            if (derived.canDisplayUpTo(text) < 0) {
                return derived;
            }
            LOGGER.warn("【证件照片】内嵌字体无法完整显示水印文案，降级为系统字体");
        }
        Font fallback = new Font(Font.SANS_SERIF, Font.PLAIN, fontSize);
        if (fallback.canDisplayUpTo(text) < 0) {
            LOGGER.warn("【证件照片】系统字体无法显示水印中文，水印可能显示为方块");
        }
        return fallback;
    }

    /**
     * 懒加载内嵌中文字体（双重检查，进程内只加载一次）
     * AWT 与 iText 是两套独立字体体系，PDF 侧注册的中文字体不会传递给 AWT，需单独加载
     */
    private static Font loadChineseFont() {
        if (fontLoadAttempted) {
            return cachedChineseFont;
        }
        synchronized (YwlyPhotoWatermarkUtil.class) {
            if (fontLoadAttempted) {
                return cachedChineseFont;
            }
            try {
                byte[] data = readResource(EMBEDDED_FONT_RESOURCE);
                if (data != null) {
                    cachedChineseFont = Font.createFont(Font.TRUETYPE_FONT, new ByteArrayInputStream(data));
                    LOGGER.info("【证件照片】成功加载内嵌中文字体：{}", EMBEDDED_FONT_RESOURCE);
                } else {
                    LOGGER.warn("【证件照片】未找到内嵌中文字体资源：{}", EMBEDDED_FONT_RESOURCE);
                }
            } catch (Exception e) {
                LOGGER.warn("【证件照片】内嵌中文字体加载失败，水印中文可能显示为方块", e);
            } finally {
                fontLoadAttempted = true;
            }
            return cachedChineseFont;
        }
    }

    /**
     * 读取 classpath 资源为字节数组；资源不存在返回 null
     */
    private static byte[] readResource(String path) throws IOException {
        InputStream is = YwlyPhotoWatermarkUtil.class.getResourceAsStream(path);
        if (is == null) {
            return null;
        }
        try {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            int len;
            while ((len = is.read(buf)) > 0) {
                out.write(buf, 0, len);
            }
            return out.toByteArray();
        } finally {
            is.close();
        }
    }
}
