package testcases;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import utils.ReadXLSData;

public class ValidateTest extends BaseTest {
	
	
	
	@Test(dataProviderClass=ReadXLSData.class, dataProvider="exceldata")
	public void login(String UserName,String Password) throws InterruptedException
	{
		driver.findElement(By.id(p1.getProperty("EnterUsername"))).sendKeys(UserName);
		driver.findElement(By.id(p1.getProperty("EnterPassword"))).sendKeys(Password);
		//driver.findElement(By.id(p1.getProperty("EnterUsername"))).sendKeys(p1.getProperty("username"));
		//driver.findElement(By.id(p1.getProperty("EnterPassword"))).sendKeys(p1.getProperty("password"));
		driver.findElement(By.id(p1.getProperty("LoginButton"))).click();
		Thread.sleep(5000);
		System.out.println("login is successful !!");
		
		
	}

	
/*	@DataProvider(name="TestData")
	public Object[][] testdata()
	{
		return new Object[][] {
			
			{"test","test1234"},
			{"test1","test435"},
			{"standard_user","secret_sauce"}
			
		};
	}*/
}
