package base;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass 
{
	public static WebDriver driver;
	
	@BeforeClass
	public void setBrowser()
	{
        WebDriverManager.chromedriver().setup();
		
	    driver = new ChromeDriver();
		
		driver.navigate().to("https://indiataxcalculator.in/interest-calculator");
		
	}
	
	@AfterClass
	public void tearDown()
	{
		driver.quit();
	}

	public String capturesScreen(String name)
	{
		String timestamp ="123";
		TakesScreenshot sh = (TakesScreenshot) driver;
		File source = sh.getScreenshotAs(OutputType.FILE);
		
		String path = "./screenshots/" + name + "_"+ timestamp +".png";
		
		File file = new File(path);
		
		source.renameTo(file);
		
		return path;
		
		
		
	}
	
}
