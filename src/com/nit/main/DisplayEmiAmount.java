package com.nit.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.config.AppConfig;
import com.nit.sbean.EmiCalculator;

public class DisplayEmiAmount {
	public static void main(String[] args) {
		ApplicationContext ctx  = new AnnotationConfigApplicationContext(AppConfig.class);
		EmiCalculator bean = ctx.getBean("ec",EmiCalculator.class);
		double amount = bean.calculateBill();
		System.out.println(" Monthly Emi is  : " + amount );
	}
}
