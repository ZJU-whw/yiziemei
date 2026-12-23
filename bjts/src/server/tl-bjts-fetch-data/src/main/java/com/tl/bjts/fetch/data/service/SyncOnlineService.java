package com.tl.bjts.fetch.data.service;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.tl.bjts.fetch.data.conf.AppProperties;
import com.tl.bjts.fetch.data.dao.BjtsMapper;
import com.tl.bjts.fetch.data.dao.JsxtMapper;
import com.tl.bjts.fetch.data.dao.TlHistoryMxDataMapper;
import com.tl.bjts.fetch.data.dao.jdgl.FgSbCancelMapper;
import com.tl.bjts.fetch.data.dao.scmdts.SbMdtsLslvYsfwFwsyMapper;
import com.tl.bjts.fetch.data.dao.scmdts.SbMdtsXthhMapper;
import com.tl.bjts.fetch.data.datasource.MultipleDataSourceHolder;
import com.tl.bjts.fetch.data.datasource.TargetDataSource;
import com.tl.bjts.fetch.data.exception.BusinessException;
import com.tl.bjts.fetch.data.exception.ResultException;
import com.tl.bjts.fetch.data.model.SimpleResult;
import com.tl.bjts.fetch.data.model.jdgl.domain.FgSbCancel;
import com.tl.bjts.fetch.data.utils.*;

import com.tl.bjts.inner.general.model.ST4Return;
import com.tl.bjts.inner.general.service.TPSbService;
import com.tl.bjts.inner.general.util.ToolUtils;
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
 * 在线同步服务
 * @author likun  2017-10-30
 *
 */
@Service
public class SyncOnlineService {
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	@Autowired
	BjtsMapper bjtsMapper;
	@Autowired
	JsxtMapper jsxtMapper;
	@Autowired
	CommonServiceImpl commonService;
	@Autowired
	FgSbCancelMapper fgSbCancelMapper;
	@Autowired
	SbMdtsXthhMapper sbMdtsXthhMapper;
	@Autowired
	TlHistoryMxDataMapper tlHistoryMxDataMapper;
	@Autowired
	SbMdtsLslvYsfwFwsyMapper sbMdtsLslvYsfwFwsyMapper;
	@Autowired
	AppProperties appProperties;
	@Autowired
	TPSbService tpSbService;

	//申报状态代码Map对象（key:sbzt_dm   value:中文含义）
	private static Map sbztMap = new HashMap();
	//申报撤回时，可以用于撤回申报数据申请的业务表
	private static String[] swbywDmArr4Withdraw= {"A0301001","A0302001","A0303001","A0304001","A0305001","A0309001","A0310001"};

	static{
		sbztMap.put(SbztDmUtils.INIT,"申报提交");
		sbztMap.put(SbztDmUtils.ZSSB_NET_TAX,"待网报受理");
		sbztMap.put(SbztDmUtils.ZSSB_FILE_READIN,"待人工受理");
		sbztMap.put(SbztDmUtils.ACCEPT,"流程已启动");
		sbztMap.put(SbztDmUtils.ENTER_SUCCESS,"申报成功");
		sbztMap.put(SbztDmUtils.FINAL_SUCCESS,"审批结束");
		sbztMap.put(SbztDmUtils.BACK,"审核退回");
		sbztMap.put(SbztDmUtils.ERROR,"申报异常");
		sbztMap.put(SbztDmUtils.PRE_SUCCESS,"申报自检通过");
		sbztMap.put(SbztDmUtils.PRE_DOUBT,"申报自检有疑点");
	}

	/**
	 * 参考文档svn \doc\设计文档\便捷退税在线同步方案.docx \在线撤回服务
	 * 在线撤回服务
	 * 流程图参见doc\设计优化\工作任务总纲（变更需求）.docx 中  编号1711-011：【云平台】企业主动申请撤回申报
	 * @param reqData {参考文档 }
	 * @return {参考文档}
	 * @throws JSONException
	 * @throws JSONException
	 * @throws IOException
	 */
	public  JSONObject withDrawOnline(JSONObject reqData) throws JSONException  {
		//返回Json（返回方）
		JSONObject retJson = new JSONObject();
		Number nsrdzdahNum=(Number)reqData.get("nsrdzdah");
		BigDecimal nsrdzdah = new BigDecimal(nsrdzdahNum.longValue());//纳税人电子档案号
		Long sbid = ((Number)reqData.get("sbid")).longValue();//申报id
		String retCode = ""; //返回代码
		String retMessage = "";//返回说明
		String retFkxx = "";//汇总表中反馈信息
		String retCode_Success = "000";//返回成功代码
		String retCode_Error = "100";//返回失败代码

		try {
			//组装查询参数paramMap
			Map<String,Object> paramMap = new HashMap<String,Object>();
			paramMap.put("nsrdzdah", nsrdzdah);
			paramMap.put("sbid", sbid);
			//根据纳税人电子档案号、申报id查询是否存在记录
			Map retHzMap = bjtsMapper.selectByIdAndNsrdzdah(paramMap);
			retHzMap = SnippetUtils.transformUpperCase(retHzMap); //map中key值大写转小写

			// 1.1 若记录不存在，直接返回允许撤回；
			if(retHzMap == null || retHzMap.size() == 0){
				retCode = retCode_Success;
			}else{
				String sbztDm = (String)retHzMap.get("sbzt_dm");//申报状态代码
				if(sbztDm.startsWith("4")){
					retCode = retCode_Success;
				}else if(sbztDm.equals(SbztDmUtils.INIT)){ //20:已提交申报状态（云平台同步过来的最初状态）
					retCode = retCode_Error;
					retMessage = "处于已提交申报中，暂时不允许撤回，请稍后再试。";
				}else if(sbztDm.equals(SbztDmUtils.ZSSB_FILE_THIRD)){//2C:（第三方接口服务，比如温州）
					retCode = retCode_Error;
					retMessage = "本次申报正处在税务管理系统处理过程中，如需撤回请联系税务局。";
				}else if(sbztDm.equals(SbztDmUtils.FINAL_SUCCESS)){//39:申报成功处理(成功最终的状态)
					retCode = retCode_Error;
					retMessage = "本次申报已审批结束，不允许撤回！";
				}else if(sbztDm.equals(SbztDmUtils.ZSSB_NET_TAX) || sbztDm.equals(SbztDmUtils.ZSSB_FILE_READIN) || sbztDm.equals(SbztDmUtils.ENTER_SUCCESS)){//2A、2B、30
					if(StringUtils.isBlank((String)retHzMap.get("tqbz"))){//提取标志为空
						boolean updateDb = true; //是否更新数据库（默认更新）  当lcslid为空 或者 lcslid非空且无效时需要更新(更新申报状态代码、流转环节、反馈信息)
						String lcslid = (String)retHzMap.get("lcslid");
						String qyhgdm = (String)retHzMap.get("qyhgdm");
						if(StringUtils.isNotBlank(lcslid)){
							ST4Return st4Return = tpSbService.stateTracking(qyhgdm,lcslid,appProperties.getSbServiceUrl());//调用自定义查询服务
							if(st4Return != null && st4Return.getSbztDm().equals(SbztDmUtils.BACK)){
								retFkxx = SnippetUtils.cutStringByU8(st4Return.getFkxx(),255);
							}else{ //自定义查询服务返回的申报状态不是申报退回
								String sbywbDm = (String)retHzMap.get("lc_id");
								retMessage = "本次申报已被税务机关受理且正在审核，如需撤回请联系主管退税机关。";
								if(ToolUtils.judgeArrContainElement(swbywDmArr4Withdraw,sbywbDm)){
									retMessage = "本次申报已被税务机关受理且正在审核，请通过【退税申报—企业撤回申报数据申请】向税局提交申报数据的撤回申请。";
								}
								retCode = retCode_Error;
								updateDb = false;
							}
						}

						if(updateDb){
							retCode = retCode_Success;
							//paramMap中加入相应要更新的数据
							paramMap.put("sbzt_dm", SbztDmUtils.BACK);
							paramMap.put("lzhj", "流程退回");
							paramMap.put("fkxx",retFkxx);
							paramMap.put("id",sbid);
							//1.更新数据库
							bjtsMapper.updateSbxxSh(paramMap);
						}
					}else{//提取标志非空
						retCode = retCode_Error;
						retMessage ="本次申报处于【" + (StringUtils.isBlank((String)sbztMap.get(sbztDm)) ? "申报流程" : sbztMap.get(sbztDm)) + "】，暂时不允许撤回，请稍后再试。";
					}
				}else {
					retCode = retCode_Error;
					retMessage = "本次申报处于【" + (StringUtils.isBlank((String)sbztMap.get(sbztDm)) ? "申报流程" : sbztMap.get(sbztDm)) + "】，暂时不允许撤回，请稍后再试。";
				}
			}
		}catch(BusinessException e){
			logger.error("申报撤回申请局端处理异常,sbid{}-{}",sbid,e);
			retCode = retCode_Error;
			retMessage = "申报撤回申请局端处理异常，请稍后再试！【" + e.getMessage() + "】";
			throw new ResultException(retCode,retMessage);
		} catch(Exception e){
			logger.error("申报撤回申请局端处理异常,sbid{}-{}",sbid,e);
			retCode = retCode_Error;
			retMessage = "申报撤回申请局端处理异常，请稍后再试！【" + e.getMessage() + "】";
			throw new ResultException(retCode,retMessage);
		}
		retJson.put("retCode", retCode);
		retJson.put("retMessage", retMessage);
		retJson.put("retFkxx", retFkxx);
		return retJson;
	}

	/**
	 * 参考文档svn \doc\设计文档\便捷退税在线同步方案.docx \获取企业信息和扩展表
	 * 在线获取企业信息和扩展表
	 * 1.组装云平台需要的json报文返回云平台，供云平台进行解析操作
	 *     1.1  组装档案表主表
	 *     1.2  组装档案表扩展表
	 * 2.局端档案表主表和扩展表
	 *     2.1  处理档案表主表(做更新操作)
	 *     2.2  处理档案扩展表(先删除，再插入)
	 * @param reqData {参考文档 }
	 * @return {参考文档}
	 * @throws JSONException
	 * @throws JSONException
	 * @throws IOException
	 */
	public JSONObject getNsrJbxxKzxx(JSONObject reqData) throws JSONException  {
		SyncOnlineService proxy=(SyncOnlineService) AopContext.currentProxy();
		//返回Json（返回方）
		JSONObject retJson = new JSONObject();
		JSONObject jbxxJson = new JSONObject();//企业基本信息
		JSONArray kzxxJsonArr = new JSONArray();//企业扩展信息
		String nsrsbh = reqData.getString("nsrsbh"); //纳税人识别号
		try {
			//组装查询参数paramMap
			Map<String,Object> paramMap = new HashMap<String,Object>();
			paramMap.put("nsrdj_no", nsrsbh);
			//1.根据纳税人识别号查看纳税人基本信息
			logger.info("【纳税人识别号】："+nsrsbh);
			Map<String,Object> nsrxxJbxxMap = proxy.selectJbxxByNsrdjNo(paramMap);
			nsrxxJbxxMap = SnippetUtils.transformUpperCase(nsrxxJbxxMap); //map中key值大写转小写
			if(nsrxxJbxxMap == null || nsrxxJbxxMap.size() == 0){
				retJson.put("retCode", "100");
				retJson.put("retMessage", "无法从税务局获取到纳税人信息。");
				return retJson;
			}

			//1.1  组装纳税人基本信息
			for(String key : nsrxxJbxxMap.keySet()){
				jbxxJson.put(key, nsrxxJbxxMap.get(key));
			}

			//根据纳税人识别号查询档案表信息
			paramMap.put("nsrsbh", nsrsbh);
			Map<String,Object> dabMap =bjtsMapper.selectNsrxxByNsrsbh(paramMap);
			dabMap = SnippetUtils.transformUpperCase(dabMap); //map中key值大写转小写
			if(dabMap == null){
				retJson.put("retCode", "100");
				retJson.put("retMessage", "无法从税务局获取到纳税人信息。");
				return retJson;
			}
			//1.2 根据纳税人电子档案号更新纳税人信息
			nsrxxJbxxMap.put("nsrdzdah", dabMap.get("nsrdzdah"));
			bjtsMapper.updateGsDjCktmsdab(nsrxxJbxxMap);

			//查询参数中添加cpcode
			paramMap.put("djxh", nsrxxJbxxMap.get("cpcode"));
			if(paramMap.get("djxh")==null){
				retJson.put("retCode", "100");
				retJson.put("retMessage", "同步失败：未获取到纳税人的税务登记序号");
				return retJson;
			}

			List<Map<String,Object>> NsrxxKzxxMapList = proxy.selectKzxxByNsrdjNo(paramMap);
			//2.1 组装纳税人扩展信息
			if(NsrxxKzxxMapList != null && NsrxxKzxxMapList.size() != 0){
				//2.2
				//根据纳税人电子档案号删除扩展表中数据
				bjtsMapper.deleteKzByNsrdzdah(nsrxxJbxxMap);

				for(Map<String,Object> nsrxxKzMap : NsrxxKzxxMapList){
					nsrxxKzMap = SnippetUtils.transformUpperCase(nsrxxKzMap); //map中key值大写转小写
					JSONObject kzxxJson = new JSONObject();//企业扩展信息
					for(String key : nsrxxKzMap.keySet()){
						kzxxJson.put(key, nsrxxKzMap.get(key));
					}
					//从sequence中获取值，然后给kzxxJson赋值
					kzxxJson.put("id", bjtsMapper.selectDabKzSeq());
					kzxxJsonArr.put(kzxxJson);

					//2.2
					//gs_dj_cktmsdab_kz中插入记录
					nsrxxKzMap.put("tbpc", 100L);//由于不用向云平台同步，这里的同步批次没有其他的意义
					nsrxxKzMap.put("nsrdzdah", dabMap.get("nsrdzdah")); //
					nsrxxKzMap.put("uuid", Tools.get32UUID());
					bjtsMapper.insertGsDjCktmsdabKz(nsrxxKzMap);
				}
				jbxxJson.put("kzxx", kzxxJsonArr);
			}

			retJson.put("jbxx", jbxxJson);
			retJson.put("retCode", "000");
			retJson.put("retMessage", "");

		} catch(Exception e){
			logger.error("获取企业信息服务出错【" + e.getMessage() + "】",e);

			String chineseStr = commonService.pickupChineseChar(e.getMessage());
			chineseStr = StringUtils.isNotBlank(chineseStr) ? (chineseStr.contains("视图不存在") ? "金三系统数据库无法连接（检查是否为公司开发环境）" : chineseStr) : "";
			String retMessage = "获取企业信息出错！【" + (StringUtils.isNotBlank(chineseStr) ? chineseStr : e.getMessage()) + "】";
			retJson.put("retCode", "100");
			retJson.put("retMessage",retMessage);
		}
		return retJson;
	}

	@TargetDataSource(name = MultipleDataSourceHolder.SHXT)
	public List<Map<String,Object>> selectKzxxByNsrdjNo(Map<String, Object> paramMap) {

		return bjtsMapper.selectKzxxByNsrdjNo(paramMap);
	}

	@TargetDataSource(name = MultipleDataSourceHolder.JSXT)
	public Map<String,Object> selectJbxxByNsrdjNo(Map<String, Object> paramMap) {
		return bjtsMapper.selectJbxxByNsrdjNo(paramMap);
	}

	/**
	 * sb_sbxx_hz表根据申报id更新启用标记
	 * 在线更新汇总表启用标记
	 * @param reqData {参考文档 }
	 * @return {参考文档}
	 * @throws JSONException
	 * @throws JSONException
	 * @throws IOException
	 */
	@Transactional
	public  JSONObject updateHzQybjOnline(JSONObject reqData) throws JSONException  {
		//返回Json（返回方）
		JSONObject retJson = new JSONObject();
		String env = (String)reqData.get("env");//环境  测试为N,生产为Y
		Long sbid = ((Number)reqData.get("sbid")).longValue();//申报id
		String retCode = ""; //返回代码
		String retMessage = "";//返回说明
		String retCode_Success = "000";//返回成功代码
		String retCode_Error = "100";//返回失败代码

		if(env.equals("N")){//开发环境不用修改
			retJson.put("retCode", retCode_Success);
			retJson.put("retMessage", retMessage);
			return retJson;
		}

		try {
			//组装查询参数paramMap
			Map<String,Object> paramMap = new HashMap<String,Object>();
			paramMap.put("sbid", sbid);
			paramMap.put("qybj", "N");
			//根据纳税人电子档案号、申报id查询是否存在记录
			bjtsMapper.updateQybjById(paramMap);

			retCode = retCode_Success;
		} catch(Exception e){
			retCode = retCode_Error;
			retMessage = "更新局端汇总表启用标记出错！【" + e.getMessage() + "】";
			throw new ResultException(retCode,retMessage);

		}finally{
			retJson.put("retCode", retCode);
			retJson.put("retMessage", retMessage);
		}
		return retJson;
	}

	/**
	 * 对云平台sb_sbxx_hz表中sbzt_dm = '20'长期不能同步回来的数据主动向局端发起请求，同步相关数据
	 * 根据申报id查询申报状态
	 * 1、如果申报状态为20，退出，否则，执行2
	 * 2、如果申报状态为43（比对有疑点） 同步类型 为sbfkxxToYun,否则为onlySbxxToYun
	 * 3、插入带同步数据表
	 * @return {参考文档}
	 * @throws JSONException
	 * @throws JSONException
	 * @throws IOException
	 */
	@Transactional
	public  JSONObject remedySbxx(JSONObject reqData) throws JSONException  {
		//返回Json（返回方）
		JSONObject retJson = new JSONObject();
		Long sbid = ((Number)reqData.get("sbid")).longValue();//申报id
		String retCode = ""; //返回代码
		String retMessage = "";//返回说明
		String retCode_Success = "000";//返回成功代码
		String retCode_Error = "100";//返回失败代码
		String syncType = "onlySbxxToYun";//同步类型，默认为只同步汇总表
		try {
			//获取同步类型代码
			String sbzt_dm = bjtsMapper.selectSbztDmById(sbid);
			if(!sbzt_dm.equals(SbztDmUtils.INIT) && !sbzt_dm.equals(SbztDmUtils.ACCEPT)){//不为20、21
				if(sbzt_dm.equals(SbztDmUtils.PRE_DOUBT)){
					syncType = "sbfkxxToYun";
				}
				commonService.insertDtbsj(sbid, syncType);
			}
			retCode = retCode_Success;

		} catch(Exception e){
			retCode = retCode_Error;
			retMessage = "对云平台sb_sbxx_hz表中sbzt_dm = '20'长期不能同步回来的数据主动向局端发起请求，同步相关数据出错！【" + e.getMessage() + "】";

			throw new ResultException(retCode,retMessage);
		}

		retJson.put("retCode", retCode);
		retJson.put("retMessage", retMessage);
		return retJson;
	}

	/**
	 * 增值税纳税反馈
	 * @return {参考文档}
	 * @throws JSONException
	 * @throws JSONException
	 * @throws IOException
	 */
	@TargetDataSource(name = MultipleDataSourceHolder.JSXT)
	public  JSONObject zzsNsfk(JSONObject reqData) throws JSONException  {
		//返回Json（返回方）
		JSONObject retJson = new JSONObject();
		String nsrsbh = reqData.getString("nsrsbh"); //纳税人识别号
		String sssq = reqData.getString("sssq"); //所属期
		String retCode = ""; //返回代码
		String retMessage = "";//返回说明
		String retCode_Success = "000";//返回成功代码
		String retCode_Error = "100";//返回失败代码
		JSONObject zzsJson = new JSONObject();
		try {
			String djxh = jsxtMapper.selectDjxhByNsrsbh(nsrsbh);
			if(StringUtils.isBlank(djxh)){
				retCode = retCode_Error;
				retMessage = "纳税人【" + nsrsbh + "】在核心征管系统中不存在登记序号。";
				return retJson;
			}

			BigDecimal mdtjse_lj_jzsy = BigDecimal.ZERO; //本年截至上期免抵退
			BigDecimal bdmdse_lj_jzsy = BigDecimal.ZERO; //本年截至上期不得抵扣税额
			BigDecimal mdtjse = BigDecimal.ZERO; //当期免抵退
			BigDecimal bdmdse = BigDecimal.ZERO; //当期不得抵扣税额
			BigDecimal qmldse_zzs = BigDecimal.ZERO; //当期留抵税额
			String dyzzsnssb = ""; //当期增值税纳税申报（默认未申报）


			List<Map<String,Object>> sqSbuuidList = new ArrayList(); //本年截至上期sbbuuid集合
			List<Map<String,Object>> dqSbuuidList = new ArrayList(); //当期sbbuuid集合

			String skssqq_sq = "";  //截至上期累计  所属时期起
			String skssqz_sq = "";  //截至上期累计  所属时期止

			String skssqq_dq = "";  //当期  所属时期起
			String skssqz_dq = "";  //当期  所属时期止
			String sssqMonth = sssq.substring(4, 6);//所属期月份
			if(!sssqMonth.equals("01")){ //非一月份
				String sq = getSq(sssq);//上期所属时期
				skssqq_sq = sq.substring(0, 4) + "0101";
				skssqz_sq = sq + DateUtils.getDaysCount(sq,"yyyyMM");

				Map<String,Object> paramMap = new HashMap<String,Object>();
				paramMap.put("djxh", djxh);
				paramMap.put("skssqq", skssqq_sq) ;
				paramMap.put("skssqz", skssqz_sq);
				sqSbuuidList = jsxtMapper.selectSbxxByDjxh(paramMap);
			}

			skssqq_dq = sssq + "01";  //以yyyyMMdd表示
			skssqz_dq = sssq + DateUtils.getDaysCount(sssq,"yyyyMM");

			Map<String,Object> paramMap = new HashMap<String,Object>();
			paramMap.put("djxh", djxh);
			paramMap.put("skssqq", skssqq_dq) ;
			paramMap.put("skssqz", skssqz_dq);
			dqSbuuidList = jsxtMapper.selectSbxxByDjxh(paramMap);

			//处理本年截至上期申报累计数（免抵退办法出口货物销售额累计数、免抵退税办法出口货物不得抵扣进项税额累计数）
			if(sqSbuuidList != null && sqSbuuidList.size() > 0){ //截至上期累计数
				paramMap.put("sqSbuuidList", SnippetUtils.transformUpperCase4List(sqSbuuidList));
				//截止上期的免抵退办法出口销售额累计
				mdtjse_lj_jzsy = jsxtMapper.selectJzsqMdtjseLj(paramMap);
				//截止上期的免抵退办法不得抵扣的进行税额累计
				bdmdse_lj_jzsy = jsxtMapper.selectJzsqBdmdseLj(paramMap);

				mdtjse_lj_jzsy =  (mdtjse_lj_jzsy == null ? BigDecimal.ZERO : mdtjse_lj_jzsy);
				bdmdse_lj_jzsy = (bdmdse_lj_jzsy == null ? BigDecimal.ZERO : bdmdse_lj_jzsy);
			}

			//处理当期数（免抵退办法出口货物销售额累计数、免抵退税办法出口货物不得抵扣进项税额累计数）
			if(dqSbuuidList != null && dqSbuuidList.size() > 0){
				paramMap.put("dqSbuuid", SnippetUtils.transformUpperCase(dqSbuuidList.get(0)).get("sbuuid"));
				//抵退税办法出口货物不得抵扣进项税额
				Map bdmdseMap = jsxtMapper.selectBdmdse(paramMap);
				//免抵退办法出口货物销售额
				Map mdtjseQmldseMap = jsxtMapper.selectMdtjseQmldse(paramMap);

				if(bdmdseMap != null){
					bdmdseMap = SnippetUtils.transformUpperCase(bdmdseMap); //map中key值大写转小写
					bdmdse = (BigDecimal)bdmdseMap.get("bdmdse");
				}

				if(mdtjseQmldseMap != null){
					mdtjseQmldseMap = SnippetUtils.transformUpperCase(mdtjseQmldseMap); //map中key值大写转小写
					mdtjse = (BigDecimal)mdtjseQmldseMap.get("mdtjse");
					qmldse_zzs = (BigDecimal)mdtjseQmldseMap.get("qmldse_zzs");
				}

				if(bdmdseMap != null && mdtjseQmldseMap != null){
					dyzzsnssb = "Y";
				}
			}

			zzsJson.put("mdtjse_lj_jzsy", mdtjse_lj_jzsy);
			zzsJson.put("mdtjse", mdtjse);
			zzsJson.put("bdmdse_lj_jzsy", bdmdse_lj_jzsy);
			zzsJson.put("bdmdse", bdmdse);
			zzsJson.put("qmldse_zzs",qmldse_zzs);
			zzsJson.put("dyzzsnssb", dyzzsnssb);

			retCode = retCode_Success;
		} catch(Exception e){
			logger.error("增值税纳税申报-纳税反馈出错！",e);
			retCode = retCode_Error;
			String chineseStr = commonService.pickupChineseChar(e.getMessage());
			chineseStr = StringUtils.isNotBlank(chineseStr) ? (chineseStr.contains("视图不存在") ? "金三系统数据库无法连接（检查是否为公司开发环境）" : chineseStr) : "";
			retMessage = "增值税纳税申报-纳税反馈出错！【" + (StringUtils.isNotBlank(chineseStr) ? chineseStr : e.getMessage()) + "】";

		}finally{
			retJson.put("retCode", retCode);
			retJson.put("retMessage", retMessage);
			retJson.put("zzsJson", zzsJson);
		}
		return retJson;
	}

	/**
	 * 获取上期
	 * @param sssq 当前属期
	 * @return  上期
	 */
	public static String getSq(String sssq){
		String sq;
		int month = Integer.parseInt(sssq.substring(4));
		if(month==1){
			sq = String.valueOf(Integer.parseInt(sssq)-89);
		}else{
			sq = String.valueOf(Integer.parseInt(sssq)-1);
		}
		return sq;
	}

	/**
	 * tl_admii用户下-根据主键查询撤单主线表是否存在数据
	 * @param lcslid  流程受理ic
	 * @return
	 */
	@TargetDataSource(name = MultipleDataSourceHolder.JDGL)
	public FgSbCancel selectFgSbCancelByPrimary(String lcslid) {
		return  fgSbCancelMapper.selectByPrimaryKey(lcslid);
	}

	@TargetDataSource(name = MultipleDataSourceHolder.SHXT)
	public JSONObject getXthhLjdata(JSONObject reqData) throws JSONException {

		//返回Json（返回方）
		JSONObject retJson = new JSONObject();
		String qyhgdm = reqData.getString("qyhgdm");
		String ckhth = reqData.getString("ckhth");
		String ckbgdh = reqData.getString("ckbgdh");


		String retCode = ""; //返回代码
		String retMessage = "";//返回说明
		String retCode_Success = "000";//返回成功代码
		String retCode_Error = "100";//返回失败代码
		JSONObject jsonData = new JSONObject();
		try {


			Map<String,Object> paramMap = new HashMap<String,Object>();
			paramMap.put("qyhgdm", qyhgdm) ;
			paramMap.put("ckhth", ckhth);
			paramMap.put("ckbgdh", ckbgdh);
			addDjxh(paramMap);

			Map map=sbMdtsXthhMapper.selectXthhLjData(paramMap);

			if(map != null){
				map = SnippetUtils.transformUpperCase(map);
				jsonData.put("mylaj",map.get("mylaj")==null?0:map.get("mylaj"));
				jsonData.put("mdtxse",map.get("mdtxse")==null?0:map.get("mdtxse"));
				jsonData.put("ljCount",map.get("ljCount")==null?0:map.get("ljCount"));
			}else {
				jsonData.put("mylaj",0);
				jsonData.put("mdtxse",0);
				jsonData.put("ljCount",0);
			}

			retCode = retCode_Success;
		} catch(Exception e){
			logger.error("先退税后核销申报附表获取累计值出错！",e);
			retCode = retCode_Error;
			String chineseStr = commonService.pickupChineseChar(e.getMessage());
			chineseStr = StringUtils.isNotBlank(chineseStr) ? (chineseStr.contains("视图不存在") ? "金三系统数据库无法连接（检查是否为公司开发环境）" : chineseStr) : "";
			retMessage = "先退税后核销申报附表获取累计值出错！【" + (StringUtils.isNotBlank(chineseStr) ? chineseStr : e.getMessage()) + "】";

		}finally{
			retJson.put("retCode", retCode);
			retJson.put("retMessage", retMessage);
			retJson.put("jsonData", jsonData);
		}
		return retJson;
	}

	@TargetDataSource(name = MultipleDataSourceHolder.SHXT)
	public JSONObject getLsvYsfwFwsyLjdata(JSONObject reqData) throws JSONException {

		//返回Json（返回方）
		JSONObject retJson = new JSONObject();
		String qyhgdm = reqData.getString("qyhgdm");
		String ckhth = reqData.getString("ckhth");


		String retCode = ""; //返回代码
		String retMessage = "";//返回说明
		String retCode_Success = "000";//返回成功代码
		String retCode_Error = "100";//返回失败代码
		JSONObject jsonData = new JSONObject();
		try {


			Map<String,Object> paramMap = new HashMap<String,Object>();
			paramMap.put("qyhgdm", qyhgdm) ;
			paramMap.put("hth", ckhth);
			addDjxh(paramMap);

			Map map=sbMdtsLslvYsfwFwsyMapper.selectLslvYswfFwsyLjData(paramMap);

			if(map != null){
				map = SnippetUtils.transformUpperCase(map);
				jsonData.put("skjemy",map.get("skjemy")==null?0:map.get("skjemy"));
				jsonData.put("skjermb",map.get("skjermb")==null?0:map.get("skjermb"));
			}else{
				jsonData.put("skjemy",0);
				jsonData.put("skjermb",0);
			}

			retCode = retCode_Success;
		} catch(Exception e){
			logger.error("应税服务收讫查询累计值出错！",e);
			retCode = retCode_Error;
			String chineseStr = commonService.pickupChineseChar(e.getMessage());
			chineseStr = StringUtils.isNotBlank(chineseStr) ? (chineseStr.contains("视图不存在") ? "金三系统数据库无法连接（检查是否为公司开发环境）" : chineseStr) : "";
			retMessage = "应税服务收讫查询累计值出错！【" + (StringUtils.isNotBlank(chineseStr) ? chineseStr : e.getMessage()) + "】";

		}finally{
			retJson.put("retCode", retCode);
			retJson.put("retMessage", retMessage);
			retJson.put("jsonData", jsonData);
		}
		return retJson;
	}

	private void  addDjxh(Map parampMap){
		parampMap.put("djxh",tlHistoryMxDataMapper.selectCpcodeByQyhgdm((String) parampMap.get("qyhgdm")));
		if(parampMap.get("djxh")==null){
			throw new BusinessException("未查询到企业海关代码，"+parampMap.get("qyhgdm")+"的纳税人登记信息");
		}
	}


}
