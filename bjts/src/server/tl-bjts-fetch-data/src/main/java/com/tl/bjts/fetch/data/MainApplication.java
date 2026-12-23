package com.tl.bjts.fetch.data;

import com.tl.common.utils.SpringContextUtil;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.Charset;
import java.util.List;


@SpringBootApplication
@ServletComponentScan
@EnableScheduling
@EnableAspectJAutoProxy(exposeProxy = true)
public class MainApplication {

	public static void main(String[] args) {
		SpringApplication.run(MainApplication.class, args);
	}

	/**
	 * 服务调用模版 开启负载
	 * @return
	 */
	@Bean
	@LoadBalanced
	RestTemplate restTemplate() {
		RestTemplate restTemplate = new RestTemplate();
		List<HttpMessageConverter<?>> converters = restTemplate.getMessageConverters();
		for(int i=0;i<converters.size();i++){
			HttpMessageConverter<?> httpMessageConverter = converters.get(i);
			if(httpMessageConverter instanceof StringHttpMessageConverter){
				converters.remove(httpMessageConverter);
				StringHttpMessageConverter converter = new StringHttpMessageConverter(Charset.forName("UTF-8"));
				converters.set(i,converter);
				break;
			}
		}
		return restTemplate;
	}

	@Bean
	SpringContextUtil springContextUtil(){
		return new SpringContextUtil();
	}
}
