package com.tl.bjts.swgl.glfw.model.dto;


import com.tl.common.ext.model.BaseListDTO;
import com.tl.common.ext.model.PageInfo;

public class TrainListDTO extends BaseListDTO {

	private Long id;
	private String topic;
	private String start;
	private String end;
	private String signFlag;

	private String qxswjgdm;//权限税务机关代码

	public String getQxswjgdm() {
		return qxswjgdm;
	}

	public void setQxswjgdm(String qxswjgdm) {
		this.qxswjgdm = qxswjgdm;
	}

	public String getSignFlag() {
		return signFlag;
	}

	public void setSignFlag(String signFlag) {
		this.signFlag = signFlag;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTopic() {
		return topic;
	}

	public void setTopic(String topic) {
		this.topic = topic;
	}

	public String getStart() {
		return start;
	}

	public void setStart(String start) {
		this.start = start;
	}

	public String getEnd() {
		return end;
	}

	public void setEnd(String end) {
		this.end = end;
	}

	@Override
	public String toString() {
		return "TrainListDTO{" +
				"id=" + id +
				", topic='" + topic + '\'' +
				", start='" + start + '\'' +
				", end='" + end + '\'' +
				", signFlag='" + signFlag + '\'' +
				'}';
	}
}
