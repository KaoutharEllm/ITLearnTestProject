package com.test.testcases;

import org.testng.annotations.Test;

import com.test.pages.BaseTest;
import com.test.pages.DashBoardPage;
import com.test.pages.LoginPage;
import com.test.utility.ReadExcelFile;

public class DashBoardTestCase extends BaseTest {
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
		
	}
}
