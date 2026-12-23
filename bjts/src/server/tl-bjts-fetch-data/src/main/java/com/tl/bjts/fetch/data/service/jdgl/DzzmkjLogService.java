package com.tl.bjts.fetch.data.service.jdgl;

import com.tl.bjts.fetch.data.model.jdgl.dto.DzzmkjDto;
import org.springframework.stereotype.Service;

/**
 * 说明：电子证明开具日志接口类
 * 作者：李坤
 * 时间：1/20/20
 */
public interface DzzmkjLogService {
    public void dealLog(DzzmkjDto dto);

}
