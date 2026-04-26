package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
WebDriver driver;

//initalization
public LoginPage(WebDriver driver) {
	this.driver = driver;
}
By username = By.id("email");
By pass = By.id("pass");
By loginbtn = By.xpath("//button[@name='login']");

public void login(String user,String pwd) {
	driver.findElement(username).sendKeys("user");
	driver.findElement(pass).sendKeys("pwd");
	driver.findElement(loginbtn).click();
	
}



}
