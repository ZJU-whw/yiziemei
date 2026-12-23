package com.tl.bjts.fetch.data.service;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;

import com.tl.bjts.fetch.data.conf.AppProperties;
import com.tl.bjts.fetch.data.dao.BjtsMapper;
import com.tl.bjts.fetch.data.dao.FpMapper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;
import com.tl.bjts.fetch.data.model.dto.FpxxDTO;
import com.tl.bjts.fetch.data.utils.SnippetUtils;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;


/**
 * 处理云平台请求发票同步服务
 * @author likun  2017-05-11
 *
 */
@Service
public class FpService {

	private Logger logger = LoggerFactory.getLogger(this.getClass());

	@Autowired
	BjtsMapper bjtsMapper;

	@Autowired
	FpMapper fpMapper;

	@Autowired
	Environment evn;

	@Autowired
	AppProperties appProperties;

	/**
	 * 发票处理服务（参考文档svn \doc\设计文档\便捷退税在线同步方案.docx 中发票同步服务）
	 * 1.根据纳税人相关信息、发票信息从电子底账系统中提取发票主表和明细表数据，生成json报文同步至云平台
	 * 2.支持多用户、多发票同步
	 * @param reqData {参考文档  bizDatas}
	 * @return {参考文档}
	 * @throws JSONException
	 * @throws JSONException
	 * @throws IOException
	 */
	public JSONObject dealFp(JSONObject reqData) throws JSONException  {
		FpService proxy=(FpService) AopContext.currentProxy();
		//返回Json（返回方）
		JSONObject retJson = new JSONObject();
		//返回业务数据Json数组（返回方）
		JSONArray retBizDatasJsonArray = new JSONArray();

		Map<String,Object> paramMap = null;
		try {
			//业务数据Json数组（请求方）
			JSONArray BizDatasJsonArray = reqData.getJSONArray("bizDatas");
			if(BizDatasJsonArray == null || BizDatasJsonArray.length() == 0){
				retJson.put("retCode", "100");
				retJson.put("retMessage", "不存在业务数据");
				return retJson;
			}

			//对不同纳税人进行处理
			for(int i = 0; i < BizDatasJsonArray.length(); i++){
				//返回业务数据Json（返回方）
				JSONObject retBizDataJson = new JSONObject();

				//返回发票Json数组（返回方）
				JSONArray retFpDatasJsonArray = new JSONArray();

				StringBuffer comment = new StringBuffer();//具体反馈信息描述

				paramMap = new HashMap<String,Object>();
				JSONObject bizData = BizDatasJsonArray.getJSONObject(i);//获取业务数据Json对象
				//转换一下Number
				Number nsrdzdahNum=(Number)bizData.get("nsrdzdah");
				BigDecimal nsrdzdah = new BigDecimal(nsrdzdahNum.longValue());
				String version = bizData.getString("version");//接口版本号

				//根据电子档案号查询纳税人信息（产品code、纳税人识别号）
				paramMap.put("nsrdzdah", nsrdzdah);
				Map nsrxxMap = bjtsMapper.selectNsrxxByNsrdzdah(paramMap);
				nsrxxMap = SnippetUtils.transformUpperCase(nsrxxMap); //map中key值大写转小写
				if(nsrxxMap == null){//纳税人信息，跳出本次循坏
					comment.append("纳税人未开通便捷退税申报服务");
					retBizDataJson.put("comment", comment.toString());//写入具体反馈信息描述
					continue;
				}
				if(BizDatasJsonArray.length() > 1){
					comment.append("纳税人识别号【" + nsrxxMap.get("nsrsbh") + "】：");
				}

				//根据审核系统产品code查询税号
				paramMap.put("djxh", nsrxxMap.get("cpcode"));
				Map<String,Object> nsrsbhMap = proxy.selectNsrsbhByCpcode(paramMap);
				nsrsbhMap = SnippetUtils.transformUpperCase(nsrsbhMap); //map中key值大写转小写

				paramMap.put("pv_nsrsbh1", nsrsbhMap.get("pv_nsrsbh1"));
				paramMap.put("pv_nsrsbh2", nsrsbhMap.get("pv_nsrsbh2"));

				//返回业务数据Json中写入版本号、纳税人电子档案号、具体反馈信息描述
				retBizDataJson.put("version", version);
				retBizDataJson.put("nsrdzdah", nsrdzdah);

				JSONArray rowDatasJsonArray = bizData.getJSONArray("rowDatas");//同一个纳税人下的发票信息Json数组
				if(rowDatasJsonArray == null || rowDatasJsonArray.length() == 0){
					comment.append("请求数据为空");
					continue;
				}

				logger.info("纳税人{}获取发票信息开始",nsrxxMap.get("nsrsbh"));
                logger.info("纳税人{}获取发票信息请求内容-{}",nsrxxMap.get("nsrsbh"),ToStringBuilder.reflectionToString(rowDatasJsonArray));
				long startTime = System.currentTimeMillis();
				StringBuffer fpdmBuffer = new StringBuffer();
				for(int j = 0; j < rowDatasJsonArray.length(); j++){
					//传入参数
					JSONObject rowDataJson = rowDatasJsonArray.getJSONObject(j);
					String fpdm = rowDataJson.getString("fpdm");//发票代码
					String fphm = rowDataJson.getString("fphm");//发票号码
					paramMap.put("p_fpdm", fpdm);
					paramMap.put("p_fphm", fphm);
					fpdmBuffer.append(fphm + ",");

					/*//检查发票数据源环境
					String evnLocal = evn.getProperty("spring.profiles.active","dev");

					if(!evnLocal.equals("pro")){
						retJson.put("retCode", "100");
						retJson.put("retMessage", "无法连接上电子抵账数据库，请检查！");
						return retJson;
					}
*/
					//查询发票主表数据

					List<Map<String,Object>> gsJxfpMxMapList=null;
					Map<String,Object> gsJxfpMap = proxy.selectFpMainDzxxcxb(paramMap);
					if(gsJxfpMap == null){

						FpxxDTO fromSdData = getDataFromSd(paramMap);

						if(fromSdData.getMain()!=null){

							gsJxfpMap=fromSdData.getMain();
							if(fromSdData.getMx()!=null){
								gsJxfpMxMapList=fromSdData.getMx();
							}

						}else{
							comment.append("发票代码【" + fpdm + "】、号码【" + fphm + "】在发票库中不存在！");
							continue;
						}
					}else {
						//查询发票明细数据
						gsJxfpMxMapList = proxy.selectFpMxDzxxcxb(paramMap);
					}

					gsJxfpMap = SnippetUtils.transformUpperCase(gsJxfpMap); //map中key值大写转小写

					if(CollectionUtils.isEmpty(gsJxfpMxMapList)){
						comment.append("发票代码【" + fpdm + "】、号码【" + fphm + "】明细数据在发票库中不存在！");
						continue;
					}

					//返回发票数据Json（返回方）
					JSONObject retFpDataJson = new JSONObject();
					//返回发票明细数据Json数组（返回方）
					JSONArray retFpMxDataJsonArray = new JSONArray();

					retFpDataJson.put("fpdm", gsJxfpMap.get("fpdm"));//发票代码
					retFpDataJson.put("fphm", gsJxfpMap.get("fphm"));//发票号码
					retFpDataJson.put("nsrsbh", gsJxfpMap.get("nsrsbh"));//纳税人识别号
					retFpDataJson.put("kprq", gsJxfpMap.get("kprq"));//发票号码
					retFpDataJson.put("dfdwsh", gsJxfpMap.get("dfdwsh"));//对方单位税号
					retFpDataJson.put("dfdwmc", gsJxfpMap.get("dfdwmc"));//对方单位名称
					retFpDataJson.put("dfdwdz", gsJxfpMap.get("dfdwdz"));//对方单位地址
					retFpDataJson.put("rzjg", gsJxfpMap.get("rzjg"));//认证结果

					//对发票明细数据进行处理
					for(Map<String,Object> gsJxfpMxMap : gsJxfpMxMapList){
						gsJxfpMxMap = SnippetUtils.transformUpperCase(gsJxfpMxMap); //map中key值大写转小写
						//返回发票明细Json（返回方）
						JSONObject retFpmxDataJson = new JSONObject();
						retFpmxDataJson.put("xh", gsJxfpMxMap.get("xh"));//序号
						retFpmxDataJson.put("spmc", gsJxfpMxMap.get("spmc"));//商品名称
						retFpmxDataJson.put("jldw", gsJxfpMxMap.get("jldw"));//计量单位
						retFpmxDataJson.put("sl", gsJxfpMxMap.get("sl"));//数量
						retFpmxDataJson.put("dj", gsJxfpMxMap.get("dj"));//单价
						retFpmxDataJson.put("je_jh", gsJxfpMxMap.get("je_jh"));//进货金额
						retFpmxDataJson.put("zslv", gsJxfpMxMap.get("zslv"));//征税率
						retFpmxDataJson.put("se_jh", gsJxfpMxMap.get("se_jh"));//进货税额
						retFpmxDataJson.put("sl_sy", gsJxfpMxMap.get("sl_sy"));//剩余数量
						retFpmxDataJson.put("je_sy", gsJxfpMxMap.get("je_sy"));//剩余金额
						retFpmxDataJson.put("se_sy", gsJxfpMxMap.get("se_sy"));//剩余税额
						retFpmxDataJson.put("qdbz", gsJxfpMxMap.get("qdbz"));//清单标志
						//发票明细数据json数组加入发票明细数据json
						retFpMxDataJsonArray.put(retFpmxDataJson);
					}

					//发票数据json加入发票明细数据json数组
					retFpDataJson.put("fpmx", retFpMxDataJsonArray);

					//发票数据json数组加入发票数据json
					retFpDatasJsonArray.put(retFpDataJson);
				}

				retBizDataJson.put("comment", comment.toString());//写入具体反馈信息描述

				//返回业务数据加入发票数据json数组
				retBizDataJson.put("fpDatas", retFpDatasJsonArray);

				//业务数据json数组加入业务数据json
				retBizDatasJsonArray.put(retBizDataJson);
				long endTime = System.currentTimeMillis();
                logger.info("纳税人{}获取发票信息结果为-{}", nsrxxMap.get("nsrsbh"),ToStringBuilder.reflectionToString(retBizDatasJsonArray));
                logger.info("纳税人{}获取发票信息{}结束，用时{}毫秒",nsrxxMap.get("nsrsbh"),fpdmBuffer.toString(),(endTime-startTime));
			}
			retJson.put("retCode", "000");
			retJson.put("retMessage","操作成功");
			//返回主json 加入返回业务数据josn数组
			retJson.put("bizDatas", retBizDatasJsonArray);

		} catch (Exception e) {
			logger.error("云平台请求发票同步服务出现异常(局端):{}" , e);
			retJson.put("retCode", "100");
			retJson.put("retMessage", "获取发票数据出现错误，请稍后再试！");
		}
		return retJson;
	}

	/**
	 *  数电发票
	 * @param paramMap
	 * @return
	 */
	private FpxxDTO getDataFromSd(Map<String,Object> paramMap){

		FpxxDTO ret = new FpxxDTO();
		try{
			FpService proxy=(FpService) AopContext.currentProxy();
			Map<String, Object> mainMap = proxy.selectFpMainDzxxcxb4Sd(paramMap);

			mainMap=SnippetUtils.transformUpperCase(mainMap);//map中key值大写转小写

			if(mainMap!=null){
				String fpdmhm=(String)mainMap.get("fpdmhm");
				paramMap.put("p_fpdm", fpdmhm.substring(0,fpdmhm.length()-8));
				paramMap.put("p_fphm", fpdmhm.substring(fpdmhm.length()-8,fpdmhm.length()));

				List<Map<String,Object>> gsJxfpMxMapList = proxy.selectFpMxDzxxcxb4Sd(paramMap);

				ret.setMain(mainMap);
				ret.setMx(gsJxfpMxMapList);
			}

			return ret;

		}finally {
			MultipleDataSourceHolder.clearDBType();
		}

	}
	@TargetDataSource(name = MultipleDataSourceHolder.DZDZ)
	public List<Map<String,Object>> selectFpMxDzxxcxb(Map<String, Object> paramMap) {

		return fpMapper.selectFpMxDzxxcxb(paramMap);
	}

	@TargetDataSource(name = MultipleDataSourceHolder.SDXT)
	public List<Map<String,Object>> selectFpMxDzxxcxb4Sd(Map<String, Object> paramMap) {

		paramMap.put("sdUser",appProperties.getSdUser());

		return fpMapper.selectFpMxDzxxcxb4Sd(paramMap);
	}

	@TargetDataSource(name = MultipleDataSourceHolder.DZDZ)
	public Map<String,Object> selectFpMainDzxxcxb(Map<String, Object> paramMap) {

		return fpMapper.selectFpMainDzxxcxb(paramMap);
	}

	@TargetDataSource(name = MultipleDataSourceHolder.SDXT)
	public Map<String,Object> selectFpMainDzxxcxb4Sd(Map<String, Object> paramMap) {

		paramMap.put("sdUser",appProperties.getSdUser());

		return fpMapper.selectFpMainDzxxcxb4Sd(paramMap);
	}



	@TargetDataSource(name = MultipleDataSourceHolder.JSXT)
	public Map<String,Object> selectNsrsbhByCpcode(Map<String, Object> paramMap) {

		return bjtsMapper.selectNsrsbhByCpcode(paramMap);
	}
}
