package instagram.genericPage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class MasterPage {
	
	public static WebDriver driver;
	public Properties prop;
	public Properties locator;
	public Properties data;
	
	//Implementing Constructor
	public MasterPage() throws Exception
	{
		//Loading config.properties files
		FileInputStream config = new FileInputStream(".\\src\\main\\resources\\Config.properties");
		prop = new Properties();
		prop.load(config);
		
		//Loading locators.properties files
		FileInputStream loc = new FileInputStream(".\\src\\main\\resources\\locators.properties");
		locator= new Properties();
		locator.load(loc);
		
		//Loading Testdata.properties files 
		FileInputStream td = new FileInputStream(".\\src\\main\\resources\\TestData.properties");
		data = new Properties();
		data.load(td);
		
		// Launching Browser
		if(prop.getProperty("browser").equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver();
		}
		else if (prop.getProperty("browser").equalsIgnoreCase("edge"))
		{
			driver= new EdgeDriver();
		}
		else if (prop.getProperty("browser").equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();
		}
		
		//Maximize the window and Launching url
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get(prop.getProperty("url"));
		
		
		
	}

}
