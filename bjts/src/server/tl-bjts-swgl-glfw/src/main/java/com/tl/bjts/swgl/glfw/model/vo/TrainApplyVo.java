package com.tl.bjts.swgl.glfw.model.vo;

import com.tl.common.ext.annotation.ExcelSetting;

import java.util.Date;

public class TrainApplyVo {
	private Long id;

	private Long trainid;
	@ExcelSetting(colTitleName = "公司名称",isFirst = true,width = 30)
	private String companyName;
	@ExcelSetting(colTitleName = "社会信用代码")
	private String shxydm;

	private String companyType;
	//企业类型中文转义
	@ExcelSetting(colTitleName = "企业类型")
	private String qylxCN;
	@ExcelSetting(colTitleName = "报名人")
	private String participant;
	@ExcelSetting(colTitleName = "报名人电话")
	private String participantTel;
	@ExcelSetting(colTitleName = "参加人")
	private String joinper;
	@ExcelSetting(colTitleName = "参加人电话")
	private String joinperTel;

	private String oicq;

	private String openid;

	private String authCode;

	private String signFlag;

	//签到中文转义
	@ExcelSetting(colTitleName = "是否签到")
	private String signFlagCN;


	private Date crtime;

	private Date uptime;


	public String getQylxCN() {
		return qylxCN;
	}

	public void setQylxCN(String qylxCN) {
		this.qylxCN = qylxCN;
	}

	public String getSignFlagCN() {
		return signFlagCN;
	}

	public void setSignFlagCN(String signFlagCN) {
		this.signFlagCN = signFlagCN;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getTrainid() {
		return trainid;
	}

	public void setTrainid(Long trainid) {
		this.trainid = trainid;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getShxydm() {
		return shxydm;
	}

	public void setShxydm(String shxydm) {
		this.shxydm = shxydm;
	}

	public String getCompanyType() {
		return companyType;
	}

	public void setCompanyType(String companyType) {
		this.companyType = companyType;
	}

	public String getParticipant() {
		return participant;
	}

	public void setParticipant(String participant) {
		this.participant = participant;
	}

	public String getParticipantTel() {
		return participantTel;
	}

	public void setParticipantTel(String participantTel) {
		this.participantTel = participantTel;
	}

	public String getJoinper() {
		return joinper;
	}

	public void setJoinper(String joinper) {
		this.joinper = joinper;
	}

	public String getJoinperTel() {
		return joinperTel;
	}

	public void setJoinperTel(String joinperTel) {
		this.joinperTel = joinperTel;
	}

	public String getOicq() {
		return oicq;
	}

	public void setOicq(String oicq) {
		this.oicq = oicq;
	}

	public String getOpenid() {
		return openid;
	}

	public void setOpenid(String openid) {
		this.openid = openid;
	}

	public String getAuthCode() {
		return authCode;
	}

	public void setAuthCode(String authCode) {
		this.authCode = authCode;
	}

	public String getSignFlag() {
		return signFlag;
	}

	public void setSignFlag(String signFlag) {
		this.signFlag = signFlag;
	}

	public Date getCrtime() {
		return crtime;
	}

	public void setCrtime(Date crtime) {
		this.crtime = crtime;
	}

	public Date getUptime() {
		return uptime;
	}

	public void setUptime(Date uptime) {
		this.uptime = uptime;
	}
}
