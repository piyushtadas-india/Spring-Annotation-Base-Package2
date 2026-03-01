package com.piyuandjava.dao.impl;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.piyuandjava.dao.ReportDao;

@Repository
@Primary
public class oracleReportDao implements ReportDao {

	@Override
	public void getReport() {

		System.out.println("getting report form oracle DB..");

	}

}
