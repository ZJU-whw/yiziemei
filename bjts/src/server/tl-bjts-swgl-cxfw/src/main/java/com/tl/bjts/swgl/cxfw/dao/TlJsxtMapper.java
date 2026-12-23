package com.tl.bjts.swgl.cxfw.dao;


import com.tl.bjts.swgl.cxfw.model.dto.dzka.NewQyxxDTO;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;


@Repository
public interface TlJsxtMapper {

    List<NewQyxxDTO.DzkaPushQyxx> selectNewQyxx(@Param("lasttime") Date lasttime, @Param("pageSize") int pageSize, @Param("lastDjxh") String lastDjxh, @Param("endDay") Date endDay);

    List<NewQyxxDTO.DzkaPushQyxx> selectQyxxByNsrs(@Param("nsrs") List<String> nsrs);
}
