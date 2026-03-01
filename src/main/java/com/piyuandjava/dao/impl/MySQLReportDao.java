package com.piyuandjava.dao.impl;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.piyuandjava.dao.ReportDao;

@Repository
public class MySQLReportDao implements ReportDao {

	@Override
	public void getReport() {

		System.out.println("getting report form Mysql DB..");

	}

}
