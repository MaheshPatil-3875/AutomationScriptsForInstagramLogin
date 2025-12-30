package instagram.genericPage;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoginPage extends CommonMethods {

	public LoginPage() throws Exception {
		super();
		// TODO Auto-generated constructor stub
	}
	
	//Define logger instance
	
	public static final Logger log = LogManager.getLogger(LoginPage.class);
	
	//click on email field
	public void clickEmail()
	{
		clickOnWebElement("EmailID");
		log.info("Clicked on Email field");
	}
	
	//Enter email into email field
	public void EnterEmail() {
		Enterdata("EmailID", "testdata1");
		log.info("Email id entered");
	}
	
	//click on password filed
	public void clickPass() {
		clickOnWebElement("Pass");
		log.info("Clicked on password filed");
	}
	
	//Enter password into password field
	public void EnterPass() {
		Enterdata("Pass", "testdata2");
		log.info("Password Entered");
	}
	
	//Click on Login button
	public void clickButton()
	{
		clickOnWebElement("Button");
		log.info("Clicked on Login button");
	}
}
