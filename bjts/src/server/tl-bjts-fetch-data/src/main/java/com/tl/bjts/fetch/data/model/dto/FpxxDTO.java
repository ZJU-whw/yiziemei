package com.tl.bjts.fetch.data.model.dto;

import java.util.List;
import java.util.Map;

/**
 * @author: Mamf
 * @date: 2023/4/6
 * @description
 */
public class FpxxDTO {

    private Map<String,Object> main;

    private List<Map<String,Object>> mx;

    public Map<String, Object> getMain() {
        return this.main;

    }

    public void setMain(Map<String, Object> main) {
        this.main = main;
    }

    public List<Map<String, Object>> getMx() {
        return this.mx;

    }

    public void setMx(List<Map<String, Object>> mx) {
        this.mx = mx;
    }
}
