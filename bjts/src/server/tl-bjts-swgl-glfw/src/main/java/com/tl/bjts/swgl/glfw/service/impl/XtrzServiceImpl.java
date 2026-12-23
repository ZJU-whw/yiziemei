package com.tl.bjts.swgl.glfw.service.impl;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.swgl.glfw.dao.XtrzMapper;
import com.tl.bjts.swgl.glfw.exception.BusinessException;
import com.tl.bjts.swgl.glfw.model.SysUser;
import com.tl.bjts.swgl.glfw.model.domain.xtrz.FgLogOperator;
import com.tl.bjts.swgl.glfw.model.domain.xtrz.FgLogSyncData;
import com.tl.bjts.swgl.glfw.model.dto.xtrz.XtczrzDTO;
import com.tl.bjts.swgl.glfw.model.dto.xtrz.XttbrzDTO;
import com.tl.bjts.swgl.glfw.model.vo.xtrz.XtczrzVO;
import com.tl.bjts.swgl.glfw.model.vo.xtrz.XttbrzVO;
import com.tl.bjts.swgl.glfw.service.XtrzService;
import com.tl.common.utils.URIs;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.Date;
import java.util.List;

/**
 * 说明：系统日志管理服务实现类
 * 作者：李坤
 * 时间：2/10/20
 */
@Service
public class XtrzServiceImpl implements XtrzService{
    @Autowired
    XtrzMapper xtrzMapper;

    @Autowired
    CommonService commonService;

    public List<XtczrzVO> queryXtczrz(XtczrzDTO dto) {
        return xtrzMapper.queryXtczrz(dto);
    }

    @Override
    public Long queryXtczrzCount(XtczrzDTO dto) {
        return xtrzMapper.queryXtczrz_Stat(dto);
    }

    @Override
    public List<XttbrzVO> queryXttbrz(XttbrzDTO dto) {
        return xtrzMapper.queryXttbrz(dto);
    }

    @Override
    public Long queryXttbrzCount(XttbrzDTO dto) {
        return xtrzMapper.queryXttbrz_Stat(dto);
    }

    @Override
    public int insertXtczrz(XtczrzDTO dto,HttpServletRequest request) {
        FgLogOperator obj = new FgLogOperator();
        obj.setId(commonService.nextVal("fg_log_operator"));
        obj.setLoglevel(dto.getLoglevel());
        obj.setFuncno(dto.getFuncno());
        obj.setActno(dto.getActno());
        obj.setLognr(dto.getLognr());
        obj.setLogtime(new Date());
        try {
            SysUser user = commonService.getCurrentUser();
            obj.setLoguser(user.getCzryDm());
        }catch (BusinessException e){
            obj.setLoguser("");
        }
        obj.setIp(URIs.getIp(request));
        obj.setMac(getLocalMacByIpAddress(URIs.getIp(request)));
        return xtrzMapper.insertXtczrz(obj);
    }

    @Override
    public int insertXttbrz(XttbrzDTO dto,HttpServletRequest request) {
        FgLogSyncData obj = new FgLogSyncData();
        obj.setId(commonService.nextVal("fg_log_sync_data"));
        obj.setLoglevel(dto.getLoglevel());
        obj.setLognr(dto.getLognr());
        obj.setLogtime(new Date());
        try {
            SysUser user = commonService.getCurrentUser();
            obj.setLoguser(user.getCzryDm());
        }catch (BusinessException e){
            obj.setLoguser("");
        }
        obj.setSyncType(dto.getSync_type());
        obj.setSyncObj(dto.getSync_obj());
        return xtrzMapper.insertXttbrz(obj);
    }

    /**
     * 根据IP地址获取mac地址(Windows)
     *
     * @param ipAddress 127.0.0.1
     * @return
     * @throws SocketException
     * @throws UnknownHostException
     */
    public static String getLocalMacByIpAddress(String ipAddress) /*throws SocketException,
        UnknownHostException*/ {
            if(StringUtils.isBlank(ipAddress)){
                return null;
            }

        String loopbackAddress = "127.0.0.1";
        // 命令行结果
        String str = "";
        String macAddress = "";

        try {
            // 如果为127.0.0.1,则获取本地MAC地址。
            if (loopbackAddress.equals(ipAddress)) {

                InetAddress inetAddress = InetAddress.getLocalHost();

                // 貌似此方法需要JDK1.6。
                byte[] mac = NetworkInterface.getByInetAddress(inetAddress)
                        .getHardwareAddress();
                if(mac == null){
                    return macAddress;
                }

                // 下面代码是把mac地址拼装成String
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < mac.length; i++) {
                    if (i != 0) {
                        sb.append("-");
                    }
                    // mac[i] & 0xFF 是为了把byte转化为正整数
                    String s = Integer.toHexString(mac[i] & 0xFF);
                    sb.append(s.length() == 1 ? 0 + s : s);
                }

                // 把字符串所有小写字母改为大写成为正规的mac地址并返回
                macAddress = sb.toString().trim().toUpperCase();

            } else {

                // 获取非本地IP的MAC地址

                String cmd = "nbtstat -A " + ipAddress;

                File file = new File("C:\\Windows\\SysWOW64");
                if (file.exists()) {
                    cmd = "C:\\Windows\\sysnative\\nbtstat.exe -A " + ipAddress;
                }

                Process p = Runtime.getRuntime()
                        .exec(cmd);

                InputStreamReader ir = new InputStreamReader(p.getInputStream());

                BufferedReader br = new BufferedReader(ir);

                while ((str = br.readLine()) != null) {
                    if (str.indexOf("MAC") > 1) {
                        macAddress = str.substring(str.indexOf("MAC") + 9, str.length());
                        macAddress = macAddress.trim();
                        break;
                    }
                }

                p.destroy();
                br.close();
                ir.close();

            }
        } catch (Exception ex) {
            return macAddress;
        }

        return macAddress;

    }

}
