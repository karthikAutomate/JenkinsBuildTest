package practicepkg;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginTestNegative 
{

	@Test
	public void LoginFlow()
	{
		WebDriverManager.chromedriver().setup();
		
		WebDriver driver = new ChromeDriver();
		
		driver.navigate().to("https://indiataxcalculator.in/interest-calculator");
		
		driver.findElement(By.cssSelector("#principal")).sendKeys("1700000");
		
		driver.findElement(By.cssSelector("[placeholder='Enter interest rate']")).sendKeys("10.7");
		
		driver.findElement(By.xpath("//input[contains(@id,'time')]")).sendKeys("45");
		
		WebElement txtbox_years = driver.findElement(By.id("time-unit"));
		
		Select select = new Select(txtbox_years);
		
		List<WebElement> options = select.getOptions();
		
		for(WebElement option : options)
		{
			String value = option.getText();
			
			if(value.equals("Months"))
			{
				option.click();
				
			}
		}
		
		WebElement element = driver.findElement(By.id("interest-type"));
		
		Select s = new Select(element);
		
		s.selectByValue("simple");
		
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		Assert.assertTrue(false);
		
	}
}
