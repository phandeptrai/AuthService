package com.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

import jakarta.servlet.Filter;
import com.demo.security.JwtAuthFilter;



@Configuration
public class WebInitializer extends AbstractAnnotationConfigDispatcherServletInitializer{
	@Override
	protected Class<?>[] getRootConfigClasses() {
	    return new Class<?>[] { AppConfig.class, MongoConfig.class, ConsulConfig.class };
	}
	@Override
	protected Class<?>[] getServletConfigClasses(){
		return new Class<?>[] {WebMvcConfig.class};
	}
	
	@Override
	protected String[] getServletMappings() {
		return new String[] {"/"};
	}

	@Override
	protected Filter[] getServletFilters() {
		return new Filter[] { new JwtAuthFilter() };
	}
}