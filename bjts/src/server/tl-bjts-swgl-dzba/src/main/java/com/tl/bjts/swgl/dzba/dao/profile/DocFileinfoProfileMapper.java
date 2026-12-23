package com.tl.bjts.swgl.dzba.dao.profile;

import com.tl.bjts.swgl.dzba.model.domain.DocFileinfoProfile;
import com.tl.bjts.swgl.dzba.utils.TlTKMapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface DocFileinfoProfileMapper extends TlTKMapper<DocFileinfoProfile> {
    int selectFileNum(@Param("nsrsbh") String nsrsbh, @Param("zmbh") String zmbh, @Param("fileType") String fileType, @Param("dbUserBjts") String dbUserBjts);
}