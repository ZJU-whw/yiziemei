package com.tl.bjts.swgl.dzba.dao.innerfile;

import com.tl.bjts.swgl.dzba.datasource.MultipleDataSourceHolder;
import com.tl.bjts.swgl.dzba.datasource.TargetDataSource;
import com.tl.bjts.swgl.dzba.model.bo.innerfile.UserInfo;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface InnerFileCommonMapper {
    @TargetDataSource(name = MultipleDataSourceHolder.SHZS)
    Long selectCurvalue(String tblname);//获取主键

    @TargetDataSource(name = MultipleDataSourceHolder.SHZS)
    int insert(@Param("tblname") String tblname, @Param("curvalue") Long curvalue); //新增序列

    @TargetDataSource(name = MultipleDataSourceHolder.SHZS)
    int updateToNextVal(@Param("tblname") String tblname, @Param("curvalue") Long curvalue);

    /**
     *  根据税号获取纳税人电子档案号
     * @param nsrsbh
     * @return
     */
    @TargetDataSource(name = MultipleDataSourceHolder.SHZS)
    Long getNsdzdahByNsrsbh(@Param("nsrsbh") String nsrsbh);

}