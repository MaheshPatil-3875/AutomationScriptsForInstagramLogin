package instagram.genericPage;

import java.awt.Desktop.Action;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CommonMethods extends MasterPage{

	public CommonMethods() throws Exception {
		super();
		// TODO Auto-generated constructor stub
	}
	
	//Click on web Element
	public void clickOnWebElement(String xpathkey) {
		driver.findElement(By.cssSelector(locator.getProperty(xpathkey))).click();
	}
	
	//Clear webElement
	public void clearWebElement(String xpathkey)
	{
		driver.findElement(By.cssSelector(locator.getProperty(xpathkey))).clear();
	}
	
	//Enter data into web field
	public void Enterdata (String xpathkey, String testdata)
	{
		driver.findElement(By.cssSelector(locator.getProperty(xpathkey))).sendKeys(data.getProperty(testdata));
	}
	
	
	//Handling mouse simulation
	public void Mouseover(String xpathkey)
	{
		Actions act = new Actions(driver);
		
		act.moveToElement(driver.findElement(By.cssSelector(locator.getProperty(xpathkey)))).build().perform();
	}
	
	//Get the List of WebElement
	public void ListofWebElement(String xpathkey, String testdata)
	{
		List<WebElement> listofWebElement = driver.findElements(By.cssSelector(locator.getProperty(xpathkey)));
		
		for(int i =0; i<= listofWebElement.size(); i++)
		{
			if(listofWebElement.get(i).getText().equalsIgnoreCase(data.getProperty(testdata)))
			{
				listofWebElement.get(i).click();
			}
		}
	}
	
	//Handling dropdown values
	public void dropdown(String xpathkey, String testdata)
	{
		WebElement wb = driver.findElement(By.cssSelector(locator.getProperty(xpathkey)));
		
		Select sel = new Select(wb);
		sel.selectByVisibleText(data.getProperty(testdata));
	}
	
	//Implementation of Explicit wait- VisibilityOfElementLocated
	public void ExpliteWait(String xpathkey, String testdata)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement web = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(locator.getProperty(xpathkey))));
		web.sendKeys(data.getProperty(testdata));
	}
	
	//Implementation of Explicit wait- ElementToBeClickable
	public void ExpliteWait2(String xpathkey, String testdata)
	{
		WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement element = wait2.until(ExpectedConditions.elementToBeClickable(By.cssSelector(locator.getProperty(xpathkey))));
		element.sendKeys(data.getProperty(testdata));
	}

}
