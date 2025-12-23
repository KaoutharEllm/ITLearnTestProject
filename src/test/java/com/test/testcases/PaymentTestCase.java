package com.test.testcases;

import org.testng.annotations.Test;

import com.test.pages.BaseTest;
import com.test.pages.DashBoardPage;
import com.test.pages.LoginPage;
import com.test.pages.PaymentPage;
import com.test.utility.ReadExcelFile;

public class PaymentTestCase extends BaseTest {
	String fileName=System.getProperty("user.dir")+"\\TestData\\TestPortalData.xlsx";

	@Test(priority =1)
	public void testcourses() 

	{
		LoginPage lp=new LoginPage(driver);
		String username= ReadExcelFile.getCellValue(fileName, "LoginData", 1, 0);
		String password= ReadExcelFile.getCellValue(fileName, "LoginData", 1, 1);
		lp.loginToPortal(username, password);
		
		DashBoardPage dp = new DashBoardPage(driver);
		
		dp.dashboardClick();
		
		PaymentPage pg = new PaymentPage(driver);
		String crdnum= ReadExcelFile.getCellValue(fileName, "CardDetails", 0, 0);
		String expdate= ReadExcelFile.getCellValue(fileName, "CardDetails", 0, 1);
		String cvcnum= ReadExcelFile.getCellValue(fileName, "CardDetails", 0, 2);
  
		pg.paymentOption(crdnum, expdate, cvcnum);
				
	}
}
