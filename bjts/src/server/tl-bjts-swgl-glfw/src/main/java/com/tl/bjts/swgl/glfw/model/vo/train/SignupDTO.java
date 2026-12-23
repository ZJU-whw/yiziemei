package com.tl.bjts.swgl.glfw.model.vo.train;

public class SignupDTO {

    private Long id;
    private Long trainid;
    private String joinper;	//	参会人员
    private String joinperTel;	//	参会人员电话
    private String companyName;
    private String shxydm;

    public Long getTrainid() {
        return trainid;
    }

    public void setTrainid(Long trainid) {
        this.trainid = trainid;
    }

    public String getShxydm() {
        return shxydm;
    }

    public void setShxydm(String shxydm) {
        this.shxydm = shxydm;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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



    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }
}
