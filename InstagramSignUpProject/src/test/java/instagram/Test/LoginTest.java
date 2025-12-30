package instagram.Test;

import java.sql.Driver;

import org.testng.annotations.Test;

import instagram.genericPage.LoginPage;

public class LoginTest {
	
	@Test
	public void loginTest() throws Exception
	{
		//Here we created Object on LoginPage
		LoginPage login = new LoginPage();
		
		login.clickEmail();
		login.EnterEmail();
		Thread.sleep(2000);
		login.clickPass();
		login.EnterPass();
		Thread.sleep(2000);
		login.clickButton();
		
	}
	
	

}
