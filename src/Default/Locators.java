package Default;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String Name="Thiruvadi";
		//System.setProperty("Webdriver.chrome.driver", "C:\\Users\\thiru\\Documents\\Drivers\\chromedriver-win64\\chromedriver.exe");
		//WebDriver driver=new ChromeDriver();
		//System.setProperty("Webdriver.gecko.driver", "C:\\Users\\thiru\\Documents\\Drivers\\geckodriver.exe");
		//WebDriver driver = new FirefoxDriver();
		System.setProperty("Webdriver.edge.driver", "C:\\Users\\thiru\\Documents\\Drivers\\edgedriver_win64\\msedgedriver.exe");
		WebDriver driver = new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		String password=getPassword(driver);
		driver.findElement(By.id("inputUsername")).sendKeys(Name);
		driver.findElement(By.name("inputPassword")).sendKeys(password);
		driver.findElement(By.id("chkboxOne")).click();
		driver.findElement(By.id("chkboxTwo")).click();
		driver.findElement(By.className("submit")).click();
		Thread.sleep(1000);
		Assert.assertEquals(driver.findElement(By.tagName("p")).getText(),"You are successfully logged in.");
		Assert.assertEquals(driver.findElement(By.xpath("//div[@class='login-container']/h2")).getText(), "Hello "+Name+",");
		driver.findElement(By.cssSelector("button[class='logout-btn']")).click();
	}

public static String getPassword(WebDriver driver) throws InterruptedException {
	driver.get("https://rahulshettyacademy.com/locatorspractice/");
	driver.findElement(By.linkText("Forgot your password?")).click();
	Thread.sleep(1000);
	driver.findElement(By.className("reset-pwd-btn")).click();
	String Pwd=driver.findElement(By.cssSelector("form p")).getText();
	String [] pass=Pwd.split("'");
	String [] word=pass[1].split("'");
	String password=word[0];
	driver.findElement(By.cssSelector("div[class='forgot-pwd-btn-conainer'] button:nth-child(1)")).click();
	Thread.sleep(1000);
	 return password;
}
}