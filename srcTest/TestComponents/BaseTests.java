package TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.*;
import pageObjects.LandingPage;
import pageObjects.LoginPage;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class BaseTests {

	public WebDriver driver;
	public LandingPage landing;
	public LoginPage login;
	public WebDriver initializeDriver() throws IOException {
		Properties prop=new Properties();
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\src\\Tests\\Resources\\GlobalData.properties");
		prop.load(fis);
		String browserName=prop.getProperty("browser");
		if(browserName.equalsIgnoreCase("Chrome")) {
		ChromeOptions options =new ChromeOptions();
		System.setProperty("Webdriver.chrome.driver", "C:\\Users\\thiru\\Documents\\Drivers\\chromedriver-win64\\chromedriver.exe");
		if(browserName.contains("headless")) {
			options.addArguments("headless");
		}
	    driver=new ChromeDriver();
	}
		else if(browserName.equalsIgnoreCase("Firefox")) {
			System.setProperty("Webdriver.chrome.driver", "C:\\Users\\thiru\\Documents\\Drivers\\geckodriver.exe");
		    driver=new FirefoxDriver();
		}
		else if(browserName.equalsIgnoreCase("Edge")) {
			System.setProperty("Webdriver.chrome.driver", "C:\\Users\\thiru\\Documents\\Drivers\\msedgedriver.exe");
		    driver=new EdgeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		return driver;
	}
	
	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException{
		String jsonContent=FileUtils.readFileToString(new File(filePath),StandardCharsets.UTF_8);
		ObjectMapper mapper= new ObjectMapper();
		List<HashMap<String,String>> data=mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){});
		return data;
	}
	
	public String getScreenshot(String testCaseName,WebDriver driver) throws IOException {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File source=ts.getScreenshotAs(OutputType.FILE);
		File file=new File(System.getProperty("user.dir")+"\\reports"+testCaseName+".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir")+"\\reports"+testCaseName+".png";
	}
	@BeforeMethod(alwaysRun=true)
	public void launchBrowser() throws IOException {
		driver=initializeDriver();
		landing=new LandingPage(driver);
	    landing.LaunchUrl();
	    login=new LoginPage(driver);
	}
	@AfterMethod(alwaysRun=true)
	public void closeBrowser() {
        driver.close();
}
}

