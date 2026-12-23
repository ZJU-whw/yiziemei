package com.tl.bjts.fetch.data.model;

import java.util.List;

public class PageInfo<T> {

    private Long total;

    private List<T> detail;

    private int offset;

    private int size;

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

    public List<T> getDetail() {
        return detail;
    }

    public void setDetail(List<T> detail) {
        this.detail = detail;
    }

    public int getOffset() {
        return offset;
    }

    public void setOffset(int offset) {
        this.offset = offset;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}
