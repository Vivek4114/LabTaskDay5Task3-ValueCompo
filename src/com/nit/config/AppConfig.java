package com.nit.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.nit.sbean.LoanDetails;

@Configuration
@ComponentScan("com.nit.sbean")
public class AppConfig {
	
	@Bean("ld")
	public LoanDetails getInstace() {
		return new LoanDetails();
	}
	
	
}
