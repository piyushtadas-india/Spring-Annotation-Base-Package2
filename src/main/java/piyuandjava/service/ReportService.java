package piyuandjava.service;

import org.springframework.stereotype.Service;

import com.piyuandjava.dao.ReportDao;

@Service
public class ReportService {

//	@Autowired
//	@Qualifier("orcale")
//	ReportDao x;

	ReportDao Dao;

	public ReportService(ReportDao dao) {

		this.Dao = dao;
	}

	public void generateReport() {

		Dao.getReport();
		System.out.println("report generated... Thank you");
	}

}
