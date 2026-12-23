package com.tl.bjts.fetch.data.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.tl.bjts.fetch.data.aop.ToLowerMapKeyAspect;
import com.tl.bjts.fetch.data.dao.BjtsMapper;
import com.tl.bjts.fetch.data.dao.FpMapper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;

import com.tl.bjts.fetch.data.exception.ResultException;
import com.tl.bjts.fetch.data.utils.ParamUtils;
import com.tl.bjts.fetch.data.utils.SnippetUtils;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


/**
 * 云平台第三方接口服务
 * 1.发票认证信息查询服务
 * 2.免退税明细查询服务
 * @author likun  2017-07-19
 *
 */
@Service
public class ThirdService {
	private  final Logger LOGGER = LoggerFactory.getLogger(ThirdService.class);

	@Autowired
	BjtsMapper bjtsMapper;

	@Autowired
	FpMapper fpMapper;
	/**
	 * 发票认证信息查询服务（参考文档svn \doc\设计文档\第三方接口\便捷退税与第三方接口与服务方案.docx中接口6）
	 * 查询反馈纳税人某一进货凭证号对应的进项发票认证明细
	 * 从电子抵账系统中获取发票认证信息，封装Json报文
	 * @param reqData {参考文档 }
	 * @return {参考文档}
	 * @throws JSONException
	 * @throws JSONException
	 * @throws IOException
	 */
	public JSONObject queryJxfpRzxx(JSONObject reqData) throws JSONException  {
		ThirdService proxy=(ThirdService) AopContext.currentProxy();
		//返回Json（返回方）
		JSONObject retJson = new JSONObject();
		//返回发票认证数据Json数组（返回方）
		JSONArray retFkDataJsonArray = new JSONArray();
		String zjType = reqData.getString("zjType");//证件类型  01海关代码02纳税人识别号
		String zjNo = reqData.getString("zjNo");//证件号码
		String jhpzhm = reqData.getString("jhpzhm");//进货凭证号 发票代码+发票号码，共18位

		//判断入参是否为空值
		if(zjType == null || zjNo == null  || jhpzhm == null || reqData.getString("clientCode") == null || reqData.getString("bizCode") == null){

			retJson.put("retCode", "100");
			retJson.put("retMessage","您好，请求参数{clientCode、bizCode、zjType、zjNo、jhpzhm}必须有值！");
			return retJson;
		}

		try {
			//组装查询参数paramMap
			Map<String,Object> paramMap = new HashMap<String,Object>();
			paramMap.put("zjType", zjType);
			paramMap.put("zjNo", zjNo);

			//根据证件类型和证件号获取纳税人相关信息（纳税人识别号、社会信用代码）
			Map dzdzParamMap = bjtsMapper.selectNsrxxByZjType(paramMap);
			dzdzParamMap = SnippetUtils.transformUpperCase(dzdzParamMap); //map中key值大写转小写
			if(dzdzParamMap == null){//纳税人信息
				retJson.put("retCode", "100");
				retJson.put("retMessage","您好，纳税人未开通便捷退税申报服务");
				return retJson;
			}

			//判断进货凭证号的长度
			if(jhpzhm.length() != 18){
				retJson.put("retCode", "100");
				retJson.put("retMessage","您好！进货凭证号的长度不为18位，请检查。");
				return retJson;
			}

			dzdzParamMap.put("fpdm", jhpzhm.substring(0, 10)); //发票代码（进货凭证号前10位）
			dzdzParamMap.put("fphm", jhpzhm.substring(10, 18));//发票号码（进货凭证号后8位）

			//电子抵账系统中查询认证信息
			List<Map<String,Object>> rzList = proxy.selectFprzThird(dzdzParamMap);
			if(rzList == null ||  rzList.size() == 0){
				retJson.put("retCode", "000");
				retJson.put("retMessage","您好！未查询到发票的认证信息。");
				return retJson;
			}

			//封装发票认证数据json数组
			for(Map<String,Object> rzMap : rzList ){
				rzMap = SnippetUtils.transformUpperCase(rzMap); //map中key值大写转小写
				//返回发票认证Json（返回方）
				JSONObject retFkDataJson = new JSONObject();
				retFkDataJson.put("jhpzhm",jhpzhm);//序号
				retFkDataJson.put("kprq", rzMap.get("kprq"));//开票日期
				retFkDataJson.put("je", rzMap.get("je"));//金额
				retFkDataJson.put("se", rzMap.get("se"));//税额
				retFkDataJson.put("rzjg", rzMap.get("rzjg"));//0：认证通过，其他：认证失败
				retFkDataJson.put("rzjgmc", rzMap.get("rzjg").equals("0") ? "认证通过" : "认证失败");//认证结果的中文描述
				retFkDataJson.put("rzsj", rzMap.get("rzsj"));//认证时间
				retFkDataJson.put("xfnsrsbh", rzMap.get("xfsbh"));//销方税号
				retFkDataJson.put("gfnsrsbh", rzMap.get("gfsbh"));//购方税号
				//发票认证数据json数组加入发票认证数据json
				retFkDataJsonArray.put(retFkDataJson);
			}

			retJson.put("fkData", retFkDataJsonArray);
			retJson.put("retCode", "000");
			retJson.put("retMessage", "操作成功");
			retJson.put("nsrsbh", dzdzParamMap.get("nsrsbh"));
			retJson.put("qyhgdm", dzdzParamMap.get("qyhgdm"));
		} catch(Exception e){
			LOGGER.error("第三方服务--发票认证信息查询服务出错：", e);
			retJson.put("retCode", "100");
			retJson.put("retMessage", "服务出现错误【" + e.getMessage() + "】");
		}

		return retJson;
	}

	@TargetDataSource(name = MultipleDataSourceHolder.DZDZ)
	public List<Map<String,Object>> selectFprzThird(Map dzdzParamMap) {
		return fpMapper.selectFprzThird(dzdzParamMap);
	}

	/**
	 * 免退税明细查询服务（参考文档svn \doc\设计文档\第三方接口\便捷退税与第三方接口与服务方案.docx中接口7）
	 * 查询反馈纳税人某一进货凭证号或者报关单号涉及的所有关联号下的进货和出口明细
	 * @param reqData {参考文档 }
	 * @return {参考文档}
	 * @throws JSONException
	 * @throws JSONException
	 * @throws IOException
	 */
	public  JSONObject queryWmmtsMxxx(JSONObject reqData) throws JSONException  {
		ThirdService proxy=(ThirdService) AopContext.currentProxy();
		//返回Json（返回方）
		JSONObject retJson = new JSONObject();
		//返回进货信息Json数组（返回方）
		JSONArray retJhDataJsonArray = new JSONArray();
		//返回出口信息Json数组（返回方）
		JSONArray retCkDataJsonArray = new JSONArray();

		String zjType = reqData.getString("zjType");//证件类型  01海关代码02纳税人识别号
		String zjNo = reqData.getString("zjNo");//证件号码
		String ywType = reqData.getString("ywType");//JHFP进货凭证号BGD报关单号
		String ywNo = reqData.getString("ywNo");//具体业务值

		//判断入参是否为空值
		if(zjType == null || zjNo == null  || ywType == null || ywNo == null || reqData.getString("clientCode") == null || reqData.getString("bizCode") == null){

			retJson.put("retCode", "100");
			retJson.put("retMessage","您好，请求参数{clientCode、bizCode、zjType、zjNo、ywType、ywNo}必须有值！");
			return retJson;
		}
		Map<String,Object> paramMap = new HashMap<String,Object>();
		paramMap.put("zjType", zjType);
		paramMap.put("zjNo", zjNo);

		try {
			//根据证件类型和证件号获取纳税人相关信息（纳税人识别号、社会信用代码）
			Map dzdzParamMap = bjtsMapper.selectNsrxxByZjType(paramMap);
			dzdzParamMap = SnippetUtils.transformUpperCase(dzdzParamMap); //map中key值大写转小写
			if(dzdzParamMap == null){//纳税人信息
				retJson.put("retCode", "100");
				retJson.put("retMessage","您好，纳税人未开通便捷退税申报服务。");
				return retJson;
			}

			//判断业务类型是否为进货凭证号、报关单号
			if(!ywType.equals("JHFP") && !ywType.equals("BGD")){
				retJson.put("retCode", "100");
				retJson.put("retMessage","您好，业务类型既不为进货凭证号，也不为报关单号，请核对。");
				return retJson;
			}

			//判断报关单号长度
			if(ywType.equals("BGD") && ywNo.length() < 18){
				retJson.put("retCode", "100");
				retJson.put("retMessage","您好，报关单号长度小于18位，请核对。");
				return retJson;
			}

			//关联号list
			List<Map<String,Object>> glhList  = new ArrayList<Map<String,Object>>();
			if(ywType.equals("JHFP")){
				dzdzParamMap.put("zyfp_no", ywNo);
				glhList = proxy.selectGlhByJhpzh(dzdzParamMap);
			}

			if(ywType.equals("BGD")){
				dzdzParamMap.put("bgd_no", ywNo);
				glhList = proxy.selectGlhByBgd(dzdzParamMap);

			}

			if(glhList.size() == 0){
				retJson.put("retCode", "000");
				retJson.put("retMessage","您好，没有查询到对应的关联号，请核对数据。");
				return retJson;
			}

			String glhs = listToString_singleQuote(glhList);//含单引号，用于sql中 in的查询

			dzdzParamMap.put("glhs", glhs);

			//审核系统进货明细数据
			List<Map<String,Object>> jhList = proxy.selectJhByGlh(dzdzParamMap);

			//审核系统出口明细数据
			List<Map<String,Object>> ckList = proxy.selectCkByGlh(dzdzParamMap);


			if((jhList == null || jhList.size() == 0) && (ckList == null || ckList.size() == 0)){
				retJson.put("retCode", "000");
				retJson.put("retMessage","您好！未查询到进货信息和出口信息。");
				return retJson;
			}

			if(jhList != null && jhList.size() > 0){
				//封装进货信息Json数组
				for(Map<String,Object> jhMap : jhList ){
					jhMap = SnippetUtils.transformUpperCase(jhMap); //map中key值大写转小写
					//返回进货信息Json（返回方）
					JSONObject retJhDataJson = new JSONObject();
					retJhDataJson.put("jhpzhm", jhMap.get("zyfp_no"));//进货凭证号
					retJhDataJson.put("sssq", jhMap.get("sb_ym"));//所属期年月
					retJhDataJson.put("sbpc", jhMap.get("sb_pc"));//申报批次
					retJhDataJson.put("glh", jhMap.get("ldlp_no"));//关联号
					retJhDataJson.put("sbno", jhMap.get("sb_no"));//申报序号
					retJhDataJson.put("szdm", jhMap.get("sz"));//税种代码
					retJhDataJson.put("kprq", jhMap.get("kpdate"));//开票日期
					retJhDataJson.put("spdm", jhMap.get("cmcode"));//商品代码
					retJhDataJson.put("spmc", jhMap.get("cmname"));//商品名称
					retJhDataJson.put("jldw", jhMap.get("cmunit"));//计量单位
					retJhDataJson.put("sl", jhMap.get("qnt"));//数量
					retJhDataJson.put("je", jhMap.get("amt"));//金额
					retJhDataJson.put("zslv", jhMap.get("zslv"));//征收税率
					retJhDataJson.put("se", jhMap.get("se"));//税额
					retJhDataJson.put("tslv", jhMap.get("tsl"));//退税率
					retJhDataJson.put("ytse", jhMap.get("ts_amt"));//应退税额
					retJhDataJson.put("bz", jhMap.get("note"));//备注
					retJhDataJson.put("spflag", jhMap.get("flag"));//审批标志
					retJhDataJson.put("xfnsrsbh", jhMap.get("ghfns_no"));//销方税号
					//进货信息Json数组加入进货信息数据json
					retJhDataJsonArray.put(retJhDataJson);
				}
			}

			if(ckList != null && ckList.size() > 0){
				//封装出口信息Json数组
				for(Map<String,Object> ckMap : ckList ){
					ckMap = SnippetUtils.transformUpperCase(ckMap); //map中key值大写转小写
					//返回进货信息Json（返回方）
					JSONObject retCkDataJson = new JSONObject();
					retCkDataJson.put("hgbgdh", ckMap.get("bgd_no"));//报关单号
					retCkDataJson.put("sssq", ckMap.get("sb_ym"));//所属期年月
					retCkDataJson.put("sbpc", ckMap.get("sb_pc"));//申报批次
					retCkDataJson.put("glh", ckMap.get("ldlp_no"));//关联号
					retCkDataJson.put("sbno", ckMap.get("sb_no"));//申报序号
					retCkDataJson.put("ckrq", ckMap.get("lj_date"));//出口日期
					retCkDataJson.put("ckfphm", ckMap.get("inv_no"));//出口发票号码
					retCkDataJson.put("dlzmh", ckMap.get("dlzm_no"));//代理证明号
					retCkDataJson.put("spdm", ckMap.get("cmcode"));//商品代码
					retCkDataJson.put("spmc", ckMap.get("cmname"));//商品名称
					retCkDataJson.put("spdm_sb", ckMap.get("sbcmcode"));//申报商品代码
					retCkDataJson.put("spmc_sb", ckMap.get("sbcmname"));//申报商品名称
					retCkDataJson.put("jldw", ckMap.get("cmunit"));//计量单位
					retCkDataJson.put("sl", ckMap.get("qnt"));//出口数量
					retCkDataJson.put("sl_ts", ckMap.get("ts_qnt"));//实际退税数量
					retCkDataJson.put("tmsxse_usd", ckMap.get("usd_amt"));//美元离岸价
					retCkDataJson.put("tmsxse", ckMap.get("rmb_amt"));//人民币离岸价
					retCkDataJson.put("je_jh", ckMap.get("ckjh_amt"));//出口进货金额
					retCkDataJson.put("tslv", ckMap.get("tsl"));//退税率
					retCkDataJson.put("tse_zzs", ckMap.get("zzs_ts_amt"));//增值税退税额
					retCkDataJson.put("tse_xfs", ckMap.get("xfs_ts_amt"));//消费税退税额
					retCkDataJson.put("bz", ckMap.get("note"));//备注
					retCkDataJson.put("htno", StringUtils.isBlank((String)ckMap.get("htno")) ? " " : ckMap.get("htno"));//合同号
					retCkDataJson.put("itemno", StringUtils.isBlank((String)ckMap.get("itemno")) ? " " : ckMap.get("itemno"));//合同项号
					retCkDataJson.put("spflag", ckMap.get("spzt"));//审批标志

					//出口信息Json数组加入出口信息数据json
					retCkDataJsonArray.put(retCkDataJson);
				}
			}

			retJson.put("jhData", retJhDataJsonArray);
			retJson.put("ckData", retCkDataJsonArray);
			retJson.put("retCode", "000");
			retJson.put("retMessage", "操作成功");
			retJson.put("nsrsbh", dzdzParamMap.get("nsrsbh"));
			retJson.put("qyhgdm", dzdzParamMap.get("qyhgdm"));
		} catch (Exception e) {
			LOGGER.error("第三方服务--免退税明细查询服务：", e);
			retJson.put("retCode", "100");
			retJson.put("retMessage", "服务出现错误【" + e.getMessage() + "】");
		}
		return retJson;
	}

	@TargetDataSource(name = MultipleDataSourceHolder.SHXT)
	public List<Map<String,Object>> selectCkByGlh(Map dzdzParamMap) {
		return bjtsMapper.selectCkByGlh(dzdzParamMap);
	}

	@TargetDataSource(name = MultipleDataSourceHolder.SHXT)
	public List<Map<String,Object>> selectJhByGlh(Map dzdzParamMap) {

		return bjtsMapper.selectJhByGlh(dzdzParamMap);
	}

	@TargetDataSource(name = MultipleDataSourceHolder.SHXT)
	public List<Map<String,Object>> selectGlhByBgd(Map dzdzParamMap) {

		return bjtsMapper.selectGlhByBgd(dzdzParamMap);
	}

	@TargetDataSource(name = MultipleDataSourceHolder.SHXT)
	public List<Map<String,Object>> selectGlhByJhpzh(Map dzdzParamMap) {

		return bjtsMapper.selectGlhByJhpzh(dzdzParamMap);
	}

	/**
	 * List<Map> 转化为含单引号的字符串,中间以逗号隔开      比如 '2014012001','2014032001','01200110'
	 * @param glhList 关联号list
	 * @return
	 */
	public static String listToString_singleQuote(List<Map<String,Object>> glhList){
		StringBuffer sbf = new StringBuffer();
		String str = "";
		for(int i = 0; i < glhList.size(); i++){
			Map glhMap = SnippetUtils.transformUpperCase(glhList.get(i)); //map中key值大写转小写
			sbf.append("'" + glhMap.get("ldlp_no") + "',");
			if(i == glhList.size() - 1){
				str = sbf.substring(0, sbf.length() - 1);
			}
		}
		return str;
	}

	public static void main(String[] args) {
		List<Map<String,Object>> list = new ArrayList<Map<String,Object>>();
		Map<String,Object> map1 = new HashMap<String,Object>();
		map1.put("ldlp_no", "2014012001");

		Map<String,Object> map2 = new HashMap<String,Object>();
		map2.put("ldlp_no", "2014032001");

		Map<String,Object> map3 = new HashMap<String,Object>();
		map3.put("ldlp_no", "01200110");
		list.add(map1);
		list.add(map2);
		list.add(map3);

		String jhpzhm = "012345678912345678";
		System.out.println(jhpzhm.substring(10, 18));

//		System.out.println(listToString_singleQuote(list));
	}
}
