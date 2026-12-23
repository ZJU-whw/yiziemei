package com.tl.bjts.fetch.data.service;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.github.pagehelper.PageHelper;
import com.tl.bjts.fetch.data.dao.BjtsMapper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;
import com.tl.bjts.fetch.data.model.vo.QysbDsbdVo;
import com.tl.bjts.fetch.data.model.vo.ScsbwtsQcVO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


/**
 * 查询审核系统服务
 *
 * @author likun 2017-07-13
 *
 */
@Service
public class CxShxtService {

	private Logger logger = LoggerFactory.getLogger(this.getClass());

	@Autowired
	BjtsMapper bjtsMapper;

	/**
	 * 计算系统当前时间和申报时间相差秒数
	 * @param now  系统当前时间
	 * @param sbsj 申报时间
	 * @return  相差秒数
	 */
	public static int diffSeconds(Date now,Date sbsj){
		return (int) ((now.getTime() - sbsj.getTime())/1000);
	}

	@TargetDataSource(name = MultipleDataSourceHolder.SHXT)
	public List<QysbDsbdVo> qysbdsbd(Map<String, String> pramMap) {
		PageHelper.offsetPage(Integer.valueOf(pramMap.get("offset").toString())-1,
				Integer.valueOf(pramMap.get("size").toString()));
		return bjtsMapper.qysbdsbd(pramMap);
	}

	/**
	 * 查询首次申报未退税清册
	 * @param pramMap
	 * @return
	 */
	@TargetDataSource(name = MultipleDataSourceHolder.SHXT)
	public List<ScsbwtsQcVO> getScsbwtsqc(Map<String, String> pramMap) {
		PageHelper.offsetPage(Integer.valueOf(pramMap.get("offset").toString()),
				Integer.valueOf(pramMap.get("size").toString()));
		return bjtsMapper.getScsbwtsQc(pramMap);
	}
}
