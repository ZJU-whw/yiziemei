package com.tl.bjts.fetch.data.service;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;
import com.tl.bjts.fetch.data.dao.BjtsMapper;
import com.tl.bjts.fetch.data.dao.JsxtMapper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;

import com.tl.bjts.fetch.data.exception.ResultException;
import com.tl.bjts.fetch.data.utils.ParamUtils;
import com.tl.bjts.fetch.data.utils.SnippetUtils;
import com.tl.bjts.fetch.data.utils.Tools;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


/**
 * 企业首次备案接口服务
 * 1.获取审核系统企业备案信息服务
 * 2.获取金三企业备案信息服务
 * @author likun  2017-07-25
 *
 */
@Service
public class FirstBaService {

	private Logger logger = LoggerFactory.getLogger(this.getClass());

	@Autowired
	BjtsMapper bjtsMapper;

	@Autowired
	JsxtMapper jsxtMapper;

	@Autowired
	CommonServiceImpl commonService;

	//退税税务机关代码{key:退税税务机关代码，value:税务机关名称}   dm_swjg表中 tsjg_bz(退税机关标志，=1表示退税机关代码）
	public Map<String,Map<String, Object>> tsswjgDmMap = new HashMap();

	/**
	 * 获取审核系统企业备案信息服务（参考首次备案云平台调用省局服务接口.doc）
	 * @param reqData {参考文档 }
	 * @return {参考文档}
	 * @throws JSONException
	 * @throws JSONException
	 * @throws IOException
	 */
	public  JSONObject getBaFromShxt(JSONObject reqData) throws JSONException  {

		FirstBaService proxy=(FirstBaService)AopContext.currentProxy();
		//返回Json（返回方）
		JSONObject retJson = new JSONObject();
		String nsrsbh = reqData.getString("nsrsbh");//纳税人识别号
		try {
			//组装查询参数paramMap
			Map<String,Object> paramMap = new HashMap<String,Object>();
			paramMap.put("nsrdj_no", nsrsbh);
			//根据纳税人电子档案号查询审核系统纳税人基本信息表中是否存在记录  GC_CPCODE_JCXX
			Map retJcxxMap = proxy.selectJbxxByNsrdjNo(paramMap);
			retJcxxMap = SnippetUtils.transformUpperCase(retJcxxMap); //map中key值大写转小写

			//如果审核系统中不存在，则直接反馈数据
			if(retJcxxMap == null || retJcxxMap.size() == 0){
				retJson.put("retCode", "000");
				retJson.put("retMessage", "");
				return retJson;
			}

//				syncNsrxxToYun(paramMap,retJcxxMap);

			//调用存储过程 p_tb_gs_nsrxx
			Map<String,Object> retProcMap = proxy.p_tb_gs_nsrxx(retJcxxMap);
			if(!retProcMap.get("av_retcode").equals("00")){
				retJson.put("retCode", "000");
				retJson.put("retMessage",retProcMap.get("av_retmsg"));
				return retJson;
			}

			//调用存储过程p_tb_gs_dj_cktmsdab、p_tb_gs_dj_cktmsdab_kz
			proxy.p_tb_gs_dj_cktmsdab(retJcxxMap);
			proxy.p_tb_gs_dj_cktmsdab_kz(retJcxxMap);

			retJson.put("retCode", "000");
			retJson.put("retMessage","您好！检测到税号【" +  nsrsbh  + "】在税务局系统中，半小时之内同步到本系统，请耐心等候。");

		} catch(Exception e){
			logger.info("首次出口备案：获取审核系统企业备案信息服务出错【" + e.getMessage() + "】");
			retJson.put("retCode", "100");
			retJson.put("retMessage", "【首次出口备案】获取审核系统企业备案信息服务出错【" + e.getMessage() + "】");
		}

		return retJson;
	}

	@TargetDataSource(name = MultipleDataSourceHolder.JSXT)
	public Map selectJbxxByNsrdjNo(Map paramMap){
		return bjtsMapper.selectJbxxByNsrdjNo(paramMap);
	}

	/**
	 * 获取金三企业备案信息服务（参考首次备案云平台调用省局服务接口.doc）
	 * @param reqData {参考文档 }
	 * @return {参考文档}
	 * @throws JSONException
	 * @throws JSONException
	 * @throws IOException
	 */
	public JSONObject getBaFromJs(JSONObject reqData) throws JSONException  {
		FirstBaService proxy=(FirstBaService)AopContext.currentProxy();
		//返回Json（返回方）
		JSONObject retJson = new JSONObject();
		try {
			String nsrsbh = reqData.getString("nsrsbh");//纳税人识别号
			String isFirst = reqData.optString("isFirst");//是否首次备案

			List<Map<String,Object>> retMapList;
			if("1".equals(isFirst)){
				retMapList = proxy.selectDjNrsxxByNsrsbh(nsrsbh);
			}else {
				retMapList = proxy.selectDjNrsxxByNsrsbhJgb(nsrsbh);
			}

			/**
			 * 这里返回的代码是010,代表从金三数据库中获取不到用户信息，返回到私有云备案业务，在备案业务中组装成相关的信息
			 */
			if(retMapList == null || retMapList.size() == 0){
				retJson.put("retCode", ParamUtils.RETCODE_010);
				retJson.put("retMessage","");
				return retJson;
			}
			//获取纳税人登记信息map对象
			Map<String,Object> retMap = retMapList.get(0);
			retMap = SnippetUtils.transformUpperCase(retMap); //map中key值大写转小写
			//返回企业备案信息Json节点
			JSONObject fkDataJson = new JSONObject();
			//dj_nsrxx表中获取
			fkDataJson.put("nsrsbh", retMap.get("nsrsbh"));//纳税人识别号 *
			fkDataJson.put("nsrmc", retMap.get("nsrmc"));//纳税人名称 *
			fkDataJson.put("zcdz", retMap.get("zcdz"));//注册地址
			fkDataJson.put("scjydz", retMap.get("scjydz"));//生产经营地址
			fkDataJson.put("djzclx_dm", retMap.get("djzclx_dm"));//登记注册类型代码 *
			fkDataJson.put("hy_dm", retMap.get("hy_dm"));//行业代码
			fkDataJson.put("shxyno", retMap.get("shxydm"));//社会信用代码 *
			fkDataJson.put("lsgx_dm", retMap.get("dwlsgx_dm"));//隶属关系代码
			fkDataJson.put("fddbrmc", retMap.get("fddbrxm"));//法人代表名称
			fkDataJson.put("frzjhm", retMap.get("fddbrsfzjhm"));//法人证件号码
			fkDataJson.put("gskyrq", retMap.get("djrq"));//工商登记开业日期

			//dj_nsrxx_kz表中获取
			fkDataJson.put("nsrdh", retMap.get("scjydlxdh"));//联系电话
			fkDataJson.put("nsryb", retMap.get("scjydyzbm"));//邮编
			fkDataJson.put("frdhhm", retMap.get("fddbryddh"));//企业法人代表电话


			JSONArray zgswList = new JSONArray();
			for (Map<String, Object> objectMap : retMapList) {
				objectMap = SnippetUtils.transformUpperCase(objectMap);
				JSONObject jsonObject = new JSONObject();

				jsonObject.put("bsy1_mc", objectMap.get("bsrxm"));//办税人姓名
				jsonObject.put("bsy1_id", objectMap.get("bsrsfzjhm"));//办税人身份证
				jsonObject.put("bsy1_dh", objectMap.get("bsryddh"));//办税人电话

				jsonObject.put("zgswjgdm", objectMap.get("zgswj_dm"));//税务机关代码 *
				//从dm_gy_swjg表中获取
				String swjgMc = (String)objectMap.get("swjgmc");
				//获取的税务机关名称长度如果大于30，从dm_swjg中获取简称
				if(Tools.getLength(swjgMc) > 30){
					//获取税务机关名称的简称
					String swjgJc = bjtsMapper.selectSwjgjcBySwjgdm ((String)objectMap.get("zgswj_dm"));
					if(StringUtils.isNotBlank(swjgJc)){
						swjgMc = swjgJc;
					}
				}

				BigDecimal djxh=(BigDecimal)objectMap.get("djxh");
				jsonObject.put("djxh", djxh);

				jsonObject.put("zgswjgmc", Tools.substringByte(swjgMc,30));//税务机关名称 *

				//根据纳税人获取银行账号、银行名称
				List<Map<String, String>> mapList;
				if("1".equals(isFirst)){
					mapList = proxy.selectYhxxByNsrsbh(nsrsbh,djxh);
				}else {
					mapList = proxy.selectYhxxByNsrsbhJgb(nsrsbh);
				}


				List<Map<String, String>> tempMapList=new ArrayList<>();
				for (Map<String, String> yhMap : mapList) {
					Map<String, String> tempMap=new HashMap<>();
					String yhzh = yhMap.get("YHZH");
					String yhmc = yhMap.get("YHMC");
					tempMap.put("yhzh", yhzh.trim());
					tempMap.put("yhmc", yhmc.trim());
					tempMap.put("yhdesc", StringUtils.trimToEmpty(yhzh)+StringUtils.trimToEmpty(yhmc));
					tempMapList.add(tempMap);
				}

				jsonObject.put("yhxx",new Gson().toJson(tempMapList)); //银行数组信息

				zgswList.put(jsonObject);
			}

			fkDataJson.put("zgswlist", zgswList);

			retJson.put("fkData", fkDataJson);
			retJson.put("retCode", "000");
			retJson.put("retMessage","");
		} catch (Exception e) {
			logger.error("首次出口备案：获取金三企业备案信息服务出错【" + e.getMessage() + "】",e);

			String chineseStr = commonService.pickupChineseChar(e.getMessage());
			chineseStr = StringUtils.isNotBlank(chineseStr) ? (chineseStr.contains("视图不存在") ? "金三系统数据库无法连接（检查是否为公司开发环境）" : chineseStr) : "";
			String retMessage = "【首次出口备案】获取金三企业备案信息服务出错！【" + (StringUtils.isNotBlank(chineseStr) ? chineseStr : e.getMessage()) + "】";
			retJson.put("retCode", "100");
			retJson.put("retMessage",retMessage);
		}

		return retJson;
	}



	@TargetDataSource(name = MultipleDataSourceHolder.JSXT)
	public List<Map<String,Object>> selectDjNrsxxByNsrsbh(String nsrsbh){
		return jsxtMapper.selectDjNrsxxByNsrsbh(nsrsbh);
	}

	@TargetDataSource(name = MultipleDataSourceHolder.JSXT)
	public List<Map<String,Object>> selectDjNrsxxByNsrsbhJgb(String nsrsbh){
		return jsxtMapper.selectDjNrsxxByNsrsbhJgb(nsrsbh);
	}

	@TargetDataSource(name = MultipleDataSourceHolder.JSXT)
	public List<Map<String,String>> selectYhxxByNsrsbh(String nsrsbh, BigDecimal djxh){
		return jsxtMapper.selectYhxxByNsrsbh(nsrsbh,djxh);
	}

	@TargetDataSource(name = MultipleDataSourceHolder.JSXT)
	public List<Map<String,String>> selectYhxxByNsrsbhJgb(String nsrsbh) {
		return jsxtMapper.selectYhxxByNsrsbhJgb(nsrsbh);
	}

	/**
	 * 同步临时档案表至局端服务（参考首次备案云平台调用省局服务接口.doc）
	 * @param reqData {参考文档 }
	 * @return {参考文档}
	 * @throws JSONException
	 * @throws JSONException
	 * @throws IOException
	 */
//	@Transactional
	public JSONObject syncTempDabToinner(JSONObject reqData) throws JSONException  {
		//返回Json（返回方）
		JSONObject retJson = new JSONObject();
		try {
			JSONObject dabDataJson = reqData.getJSONObject("dabData");
			String nsrdzdah = dabDataJson.getString("nsrdzdah");//纳税人电子档案号
			String nsrsbh = dabDataJson.optString("nsrsbh");//纳税人识别号
			String qyhgdm = dabDataJson.optString("qyhgdm");//企业海关代码
			String nsrmc = dabDataJson.optString("nsrmc");//纳税人名称
			String swjg_dm = dabDataJson.optString("swjg_dm");//税务机关代码
			String qylx_dm = dabDataJson.optString("qylx_dm");//企业类型代码
			String tsjsfs_dm = dabDataJson.optString("tsjsfs_dm");//退税计算方式代码


			String djxh="";
			if(dabDataJson.has("djxh")){
				djxh = dabDataJson.getString("djxh");
			}



			if(StringUtils.isBlank(nsrsbh)){
				throw new ResultException("100","【统一社会信用代码/纳税人识别号】不能为空！");
			}

			if(StringUtils.isBlank(qyhgdm)){
				throw new ResultException("100","【企业海关代码】不能为空！");
			}

			if(StringUtils.isBlank(nsrmc)){
				throw new ResultException("100","【纳税人名称】不能为空！");
			}

			if(StringUtils.isBlank(swjg_dm)){
				throw new ResultException("100","【主管税务机关代码】不能为空！");
			}

			if(StringUtils.isBlank(qylx_dm)){
				throw new ResultException("100","【企业类型】不能为空！");
			}

			if(StringUtils.isBlank(tsjsfs_dm)){
				throw new ResultException("100","【退税计算方式】不能为空！");
			}
			//入库参数
			Map<String,Object> paramMap = new HashMap<String,Object>();
			paramMap.put("nsrdzdah", new BigDecimal(nsrdzdah).multiply(new BigDecimal(-1))); //纳税人电子档案号取负数
			paramMap.put("qyhgdm", qyhgdm);
			paramMap.put("nsrmc",nsrmc);
			paramMap.put("nsrsbh",nsrsbh);
			paramMap.put("swjg_dm", getTsjgDm(swjg_dm));
			paramMap.put("qylx_dm", qylx_dm);
			paramMap.put("tsjsfs_dm", tsjsfs_dm);
			paramMap.put("djxh", djxh);

			//根据nsrsbh查询记录
			Map retdabMap = bjtsMapper.selectNsrxxByNsrsbh(paramMap);
			retdabMap = SnippetUtils.transformUpperCase(retdabMap); //map中key值大写转小写
			if(retdabMap == null){
				//gs_dj_cktmsdab中新增nsrdzdah为负数的临时记录（用于审核助手）
				bjtsMapper.insertGsDjCktmsdabForFirst(paramMap);
			}else{
				BigDecimal nsrdzdahDb = (BigDecimal) retdabMap.get("nsrdzdah");
				String zxFlag = (String)retdabMap.get("zx_flag"); //注销标志
				//存在nsrdzdah大于0并且企业没有注销，不允许企业提交备案
				if(nsrdzdahDb.compareTo(BigDecimal.ZERO) > 0 && (StringUtils.isBlank(zxFlag) || !zxFlag.equals("Y"))){
					throw new ResultException("100","税号【" + nsrsbh + "】在局端已经存在,不允许再次备案,请核对税号是否正确。");
				}
				//gs_dj_cktmsdab中更新
				bjtsMapper.updateCktmsdabForFirst(paramMap);
			}

			retJson.put("retCode", "000");
			retJson.put("retMessage","");
		} catch (ResultException e) {
			throw e;
		}catch (Exception e) {
			logger.info("首次出口备案：同步临时档案表至局端服务出错【" + e.getMessage() + "】");

			String retMessage="【首次出口备案】同步临时档案表至局端服务出错【" + e.getMessage() + "】";

			throw new ResultException("100",retMessage);
		}

		return retJson;
	}

	/**
	 * 调用毛的存储过程
	 */
	@TargetDataSource(name = MultipleDataSourceHolder.SHZS)
	public Map<String,Object> p_tb_gs_nsrxx(Map<String,Object> retJcxxMap) {

		Map<String,Object> ProcMap = new HashMap<String,Object>();
		ProcMap.put("av_qyhgdm", retJcxxMap.get("qyhgdm"));

		bjtsMapper.P_TB_GS_NSRXX(ProcMap);
		return ProcMap;
	}

	/**
	 * 调用毛的存储过程
	 */
	@TargetDataSource(name = MultipleDataSourceHolder.SHZS)
	public  void p_tb_gs_dj_cktmsdab(Map<String,Object> retJcxxMap) {

		Map<String,Object> ProcMap = new HashMap<String,Object>();
		ProcMap.put("av_qyhgdm", retJcxxMap.get("cpcode"));
		ProcMap.put("av_tblx", "new");

		bjtsMapper.P_TB_GS_DJ_CKTMSDAB(ProcMap);
	}

	/**
	 * 调用毛的存储过程
	 */
	@TargetDataSource(name = MultipleDataSourceHolder.SHZS)
	public  void p_tb_gs_dj_cktmsdab_kz(Map<String,Object> retJcxxMap) {

		Map<String,Object> ProcMap = new HashMap<String,Object>();
		ProcMap.put("av_qyhgdm", retJcxxMap.get("cpcode"));
		ProcMap.put("av_tblx", "new");

		bjtsMapper.P_TB_GS_DJ_CKTMSDAB_KZ(ProcMap);
	}


	@TargetDataSource(name = MultipleDataSourceHolder.SHXT)
	public  Map selectNameBySwjgDm(String zgswjgdm) {
		return bjtsMapper.selectNameBySwjgDm(zgswjgdm);
	}

	/**
	 * 获取退税税务机关代码
	 * 逻辑：
	 1）map.get(zgswjgdm),如果命中则返回zgswjgdm为退税机关代码
	 2）get结果为null，则从zgswjgdm尾部开始按2位递加判断，当2位不是'00'时，改为00，再重复第1步

	 * @param zgswjgdm 征管税务机关代码
	 * @return  退税税务机关代码
	 */
	private String getTsjgDm(String zgswjgdm){
		FirstBaService proxy=(FirstBaService)AopContext.currentProxy();
		try {
			if(tsswjgDmMap == null || tsswjgDmMap.size() == 0){
				tsswjgDmMap = bjtsMapper.selectBySwjgdm(new HashMap());
			}

			if(zgswjgdm.length()< 11){
				throw new ResultException("100", "您好！【主管税务机关代码】长度应该为11位，请核查。");
			}

			//检索tssh.swcode，看审核系统的机关代码表里有没有（有可能是新增的）
			if(tsswjgDmMap.get(zgswjgdm) == null) {
				Map swjgMap = proxy.selectNameBySwjgDm(zgswjgdm);
				swjgMap = SnippetUtils.transformUpperCase(swjgMap); //map中key值大写转小写
				//若审核系统中存在，则要更新dm_swjg表
				if(swjgMap != null) {
					String swjgJc = bjtsMapper.selectSwjgjcBySwjgdm(zgswjgdm);
					if(StringUtils.isNotBlank(swjgJc)) {
						bjtsMapper.updateTsjgBzBySwjgdm(zgswjgdm);
					}else {
						Map paramMap = new HashMap();
						paramMap.put("swjg_dm", zgswjgdm);
						paramMap.put("swjg_mc", swjgMap.get("name")); //税务机关名称
						paramMap.put("swjg_jc", swjgMap.get("swjgjc")); //税务机关简称
						paramMap.put("swjg_dm_sj", swjgMap.get("up_swcode")); //税务机关上级代码
						bjtsMapper.insertMap(paramMap);
					}
					//由于是应用服务器启动时加载的，所以这里需要置null,方便更新或新增后再次加载
					tsswjgDmMap = null;
				}

			}else {

//		        	举例：
//		        	zgswjgdm=13309913000
//		        	map.get(zgswjgdm)为null，则开始2位递加循环判断
//		        	  第1次：zgswjgdm=13309910000，map.get(zgswjgdm)还是null
//		        	  第2次：zgswjgdm=13309000000，map.get(zgswjgdm)非空，则返回退税机关代码=13309000000
				String []zgswjgdmArr = new String[]{zgswjgdm,zgswjgdm.substring(0,9) + "00",zgswjgdm.substring(0,7) + "0000",zgswjgdm.substring(0,5) + "000000"};
				for(int i = 0; i < zgswjgdmArr.length; i++){
					if(tsswjgDmMap.get(zgswjgdmArr[i]) != null){
						return zgswjgdmArr[i];
					}
					if(i == (zgswjgdmArr.length -1)){
						throw new ResultException("100", "您好！根据税务机关代码【" + zgswjgdm + "】找不到对应的退税税务机关代码");
					}
				}
			}
		}
		catch (Exception e) {
			logger.info("获取退税税务机关代码出错【" + e.getMessage() + "】,原税务机关代码：" + zgswjgdm);
			throw new ResultException("100",e.getMessage());
		}

		return zgswjgdm;
	}

}
