package com.tl.bjts.swgl.glfw.model.dto.train;

/**
 * 说明：微信ticket
 * 作者：李坤
 * 时间：1/15/19
 */
public class WinxinTicketDTO {
    private Long id;
    private String ticket;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTicket() {
        return ticket;
    }

    public void setTicket(String ticket) {
        this.ticket = ticket;
    }
}
