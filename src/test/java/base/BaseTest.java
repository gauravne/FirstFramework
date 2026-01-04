package base;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {

	public WebDriver driver;
	public static Properties p = new Properties();
	public static FileReader fr;
	
	public static FileReader fr1;
	public static Properties p1 = new Properties();


	@BeforeMethod
	public void setUp() throws IOException
	{
		FileReader fr1 = new FileReader(System.getProperty("user.dir")+"\\src\\test\\resources\\config\\locators.properties");
		p1.load(fr1);
		FileReader fr = new FileReader(System.getProperty("user.dir")+"\\src\\test\\resources\\config\\config.properties");
		p.load(fr);
		if(p.getProperty("browser").equalsIgnoreCase("chrome"))
		{
			ChromeOptions options = new ChromeOptions();
			
			options.addArguments("--start-maximized");
			options.addArguments("--disable-notifications");
			options.addArguments("--remote-allow-origins=*");
			// DO NOT add --headless
			driver = new ChromeDriver(options);
			
		WebDriverManager.chromedriver().setup();
		// driver = new ChromeDriver();
		 driver.get(p.getProperty("testurl"));
		 driver.manage().window().maximize();
		}
		else if(p.getProperty("browser").equalsIgnoreCase("edge"))
		{
			
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			driver.get(p.getProperty("testurl"));
			driver.manage().window().maximize();
		}
	}
		@AfterMethod
		public void tearDown()
		{
			driver.quit();
		}
	

}
