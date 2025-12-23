package com.test.testcases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.test.pages.BaseTest;
import com.test.pages.LoginPage;
import com.test.utility.ReadExcelFile;

public class LoginTestDriverData extends BaseTest{
	String fileName=System.getProperty("user.dir")+"\\TestData\\TestExcel.xlsx";
	@Test(priority =1, dataProvider="LoginDataProvider")

void verifyLogin(String userEmail, String userPwd) throws IOException {
		LoginPage lp=new LoginPage(driver);
//		String username="Demo12";
//		String password="Test123456$";
		lp.loginToPortal(userEmail, userPwd);
		
		if(userEmail.equals("Demo12") && userPwd.equals("Test123456$"))
		{
			System.out.println("Test Passed");
			Assert.assertTrue(true);
			lp.logout();
		}
		else
		{
			captureScreenShot(driver,"VerifyLogin");
			Assert.assertTrue(false);
		}
}
	@DataProvider(name="LoginDataProvider")
	public String[][] LoginDataProvider()
	{
		
		int ttlRows= ReadExcelFile.getRowCount(fileName, "LoginData");
		int ttlColumns= ReadExcelFile.getColCount(fileName, "LoginData");
		
		if (ttlRows <= 1) {
		    throw new RuntimeException(
		        "No data rows found in Excel sheet LoginData. Rows=" + ttlRows
		    );
		}
		if (ttlColumns <= 0) {
		    throw new RuntimeException(
		        "No columns found in Excel sheet LoginData. Columns=" + ttlColumns
		    );
		}
		
		String data[][]= new String[ttlRows-1][ttlColumns];
		
		for(int i=1;i<ttlRows;i++)
		{
			for(int j=0;j<ttlColumns;j++)
			{
				data[i-1][j]=ReadExcelFile.getCellValue(fileName, "LoginData", i, j);
			}
		}
		return data;
	}
}
