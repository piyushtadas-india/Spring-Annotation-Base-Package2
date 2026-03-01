package com.piyuandjava;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import piyuandjava.service.ReportService;

public class Test {

	public static void main(String[] args) {

		ApplicationContext context = new AnnotationConfigApplicationContext(Confi.class);
           
	      ReportService bean =	context.getBean(ReportService.class);
	      bean.generateReport();
	}
}
