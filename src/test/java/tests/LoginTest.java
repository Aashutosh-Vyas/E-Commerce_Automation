package tests;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import listeners.TestListener;
import pages.LoginPage;
import utils.BaseClass;
import utils.ExcelUtil;

@Listeners(TestListener.class)
public class LoginTest extends BaseClass{
	
	@DataProvider(name="demo file")
	public Object [][] getData() throws Exception{
		return ExcelUtil.getData();	}
	
@Test(dataProvider="demo file")
	public void loginTest(String user,String pwd) throws Exception{
	System.out.println("Username: "+user);
	System.out.println("Pwd: "+pwd);
	Thread.sleep(3000);
		LoginPage lp = new LoginPage(driver);
		lp.login(user, pwd);
	}
}

