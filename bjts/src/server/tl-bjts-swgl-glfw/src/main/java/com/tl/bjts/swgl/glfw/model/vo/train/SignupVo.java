package com.tl.bjts.swgl.glfw.model.vo.train;

public class SignupVo {
    private Long id;
    private String authCode;	//	签到码
    private String participant;	//	报名人员
    private String participantTel;	//	报名人员
    private String joinper;	//	参会人员
    private String joinperTel;	//	参会人员电话
    private String topic;
    private String companyName;

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAuthCode() {
        return authCode;
    }

    public void setAuthCode(String authCode) {
        this.authCode = authCode;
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
}
