package com.tl.bjts.swgl.dzba.model.dto.inspect.year;

import com.tl.common.ext.annotation.NotEmpty;

import java.util.List;

/**
 * @描述: 年度单证核查-参数配置dto
 * @作者: likun
 * @时间: 2022/3/1 11:42
 */
public class InspectConfigureDTO {

    @NotEmpty(msg = "保存的配置数据不能为空")
    private List<ConfigrueDTO> configData;

    public List<ConfigrueDTO> getConfigData() {
        return configData;
    }

    public void setConfigData(List<ConfigrueDTO> configData) {
        this.configData = configData;
    }

    public class ConfigrueDTO{
        private Long id; //新增传值为空，保存传值查询返回的id
        private String configType; //配置类型(参见下面字典说明)
        private Object configValue; //配置内容
        private Object configExtend; //扩展内容（目前传值为空

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getConfigType() {
            return configType;
        }

        public void setConfigType(String configType) {
            this.configType = configType;
        }

        public Object getConfigValue() {
            return configValue;
        }

        public void setConfigValue(Object configValue) {
            this.configValue = configValue;
        }

        public Object getConfigExtend() {
            return configExtend;
        }

        public void setConfigExtend(Object configExtend) {
            this.configExtend = configExtend;
        }
    }
}
