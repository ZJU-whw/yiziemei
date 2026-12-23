package com.tl.bjts.fetch.data.dao.jdgl;

import com.tl.bjts.fetch.data.model.dto.HisDataDownloadDTO;
import com.tl.bjts.fetch.data.model.jdgl.domain.CktsSbMdtCkmxProfile;
import com.tl.bjts.fetch.data.utils.TlMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CktsSbMdtCkmxProfileMapper extends TlMapper<CktsSbMdtCkmxProfile> {

    List<CktsSbMdtCkmxProfile> selectList(HisDataDownloadDTO dto);
}