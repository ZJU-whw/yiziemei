package com.tl.bjts.swgl.dzba.dao;

import com.tl.bjts.swgl.dzba.model.domain.CatalogFileProfile;
import com.tl.bjts.swgl.dzba.model.domain.file.DocFileInfo;
import com.tl.bjts.swgl.dzba.model.domain.file.DocFileInfoKz;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;


@Repository
public interface FileMapper {

    /**
     * 根据业务数据获取文件信息
     * @param busiType 业务类型
     * @param busiKey 业务主键
     * @param dbUserBjts 局端bjts同户名前缀
     * @return
     */
    DocFileInfo getDocFileInfoByBiz(@Param("busiType") String busiType,@Param("busiKey") Long busiKey,@Param("dbUserBjts") String dbUserBjts);

    /**
     * 根据id查询文件扩展表
     * @param fileId 文件id
     * @param dbUserBjts 局端bjts同户名前缀
     * @return DocFileInfoKz
     */
    DocFileInfoKz getDocFileInfoKzById(@Param("fileId") Long fileId, @Param("dbUserBjts") String dbUserBjts);

    /**
     * 新增文件扩展表
     * @param docFileInfoKz
     * @return
     */
    int insertDocFileInfoKz(DocFileInfoKz docFileInfoKz);

    /**
     * 更新文件扩展表
     * @param docFileInfoKz
     * @return
     */
    int updateDocFileInfoKz(DocFileInfoKz docFileInfoKz);

    /**
     *  根据业务信息查询是否存在附件
     * @param busitype 业务类型
     * @param busikey 业务主键
     * @return 是否存在数据
     */
    int selectDocFileInfoByBiz(@Param("busitype") String busitype,@Param("busikey") Long busikey, @Param("dbUserBjts") String dbUserBjts);

    /**
     *  更新单证文件表的意见备注信息
     * @param profile
     * @return
     */
    int updateCatalogFileRemark(CatalogFileProfile profile);

    /**
     *  根据文件id获取数据
     * @param dbUserBjts 数据库用户名
     * @param fileId 文件id
     * @return
     */
    DocFileInfo getDocFileinfoByPrimary(@Param("dbUserBjts") String dbUserBjts, @Param("fileId") Long fileId);
    /**
     *  根据文件id删除数据
     * @param dbUserBjts 数据库用户名
     * @param fileId 文件id
     * @return
     */
    int deleteByPrimaryKey(@Param("dbUserBjts") String dbUserBjts, @Param("fileId") Long fileId);

}