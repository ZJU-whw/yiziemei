package com.tl.bjts.swgl.dzba.utils;

import com.tl.common.utils.CryptManager;

import java.util.HashMap;

/**
 * copy from tl-common 2.0.0
 */
public class FileTypeUtils {
    public static String FILE_TYPE_PDF = "pdf";
    public static String FILE_TYPE_JPG = "jpg";
    public static String FILE_TYPE_PNG = "png";
    public static String FILE_TYPE_GIF = "gif";
    public static String FILE_TYPE_TIF = "tif";
    public static String FILE_TYPE_BMP = "bmp";
    public static String FILE_TYPE_DWG = "dwg";
    public static String FILE_TYPE_PSD = "psd";
    public static String FILE_TYPE_RTF = "rtf";
    public static String FILE_TYPE_XML = "xml";
    public static String FILE_TYPE_HTML = "html";
    public static String FILE_TYPE_DOC = "doc";
    public static String FILE_TYPE_DOCX = "docx";
    public static String FILE_TYPE_RAR = "rar";
    public static String FILE_TYPE_WAV = "wav";
    public static String FILE_TYPE_AVI = "avi";
    public static String FILE_TYPE_RM = "rm";
    public static String FILE_TYPE_MOV = "mov";
    public static String FILE_TYPE_ASF = "asf";
    public static String FILE_TYPE_MID = "mid";
    public static String FILE_TYPE_GZ = "gz";
    public static String FILE_TYPE_EXEORDLL = "exe/dll";
    public static String FILE_TYPE_TXT = "txt";
    private static final HashMap<String, String> mFileTypes = new HashMap();

    public FileTypeUtils() {
    }

    public static boolean checkFileType(byte[] bs, String fileType) throws Exception {
        if (bs != null && bs.length > 0) {
            if (!mFileTypes.containsKey(fileType)) {
                throw new Exception("FileType:" + fileType + " Not Supported");
            } else {
                int start = 0;
                String sign = mFileTypes.get(fileType);
                int len = sign.length() / 2;
                byte[] bytes = new byte[len];
                if (fileType.equals(FILE_TYPE_PDF)) {
                    for(int i = 0; i < bs.length; ++i) {
                        if (bs[i] == 37) {
                            start = i;
                            break;
                        }
                    }
                }

                System.arraycopy(bs, start, bytes, 0, len);
                String header = CryptManager.byteToHex(bytes);
                return sign.equalsIgnoreCase(header);
            }
        } else {
            throw new Exception("Invaild Params,null or empty");
        }
    }

    static {
        mFileTypes.put(FILE_TYPE_JPG, "FFD8FF");
        mFileTypes.put(FILE_TYPE_PNG, "89504E47");
        mFileTypes.put(FILE_TYPE_GIF, "47494638");
        mFileTypes.put(FILE_TYPE_TIF, "49492A00");
        mFileTypes.put(FILE_TYPE_BMP, "424D");
        mFileTypes.put(FILE_TYPE_DWG, "41433130");
        mFileTypes.put(FILE_TYPE_PSD, "38425053");
        mFileTypes.put(FILE_TYPE_RTF, "7B5C727466");
        mFileTypes.put(FILE_TYPE_XML, "3C3F786D6C");
        mFileTypes.put(FILE_TYPE_HTML, "68746D6C3E");
        mFileTypes.put(FILE_TYPE_DOC, "D0CF11E0");
        mFileTypes.put(FILE_TYPE_PDF, "25504446");
        mFileTypes.put(FILE_TYPE_DOCX, "504B0304");
        mFileTypes.put(FILE_TYPE_RAR, "52617221");
        mFileTypes.put(FILE_TYPE_WAV, "57415645");
        mFileTypes.put(FILE_TYPE_AVI, "41564920");
        mFileTypes.put(FILE_TYPE_RM, "2E524D46");
        mFileTypes.put(FILE_TYPE_MOV, "6D6F6F76");
        mFileTypes.put(FILE_TYPE_ASF, "3026B2758E66CF11");
        mFileTypes.put(FILE_TYPE_MID, "4D546864");
        mFileTypes.put(FILE_TYPE_GZ, "1F8B08");
        mFileTypes.put(FILE_TYPE_EXEORDLL, "4D5A9000");
        mFileTypes.put(FILE_TYPE_TXT, "75736167");
    }
}
