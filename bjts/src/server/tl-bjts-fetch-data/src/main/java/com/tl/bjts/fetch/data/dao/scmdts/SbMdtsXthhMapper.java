package com.tl.bjts.fetch.data.dao.scmdts;

import com.tl.bjts.fetch.data.dao.TlHistoryDataMapper;
import org.springframework.stereotype.Repository;

import java.util.Map;
@Repository
public interface SbMdtsXthhMapper extends TlHistoryDataMapper {

    Map selectXthhLjData(Map paramMap);

}
