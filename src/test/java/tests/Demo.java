package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Demo {

	@Test
	public void Facebook() throws Exception{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(2000));
	
		driver.get("https://qa.solv.com.au/#/app/core/login");
		driver.findElement(By.xpath("//input[@name='accountUsername']")).sendKeys("practical.user@automation.com");
		driver.findElement(By.xpath("//input[@name='accountPassword']")).sendKeys("Automation@123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		wait.until(ExpectedConditions.titleContains("Dash"));
		System.out.println(driver.getTitle());
		driver.findElement(By.id("btnCollapse")).click();
		driver.findElement(By.xpath("//a[contains(text(),'Add an Incident')]")).click();
	WebElement mainPerson =	driver.findElement(By.xpath("//div[@ng-model='answer.answerData.personUser']"));
	mainPerson.click();
	
		
		
		
		
		
		//driver.quit();
	}

}
