package Default;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Assignment3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\thiru\\Documents\\Drivers\\chromedriver-win64\\chromedriver.exe");
		ChromeOptions options = new ChromeOptions();
		Map<String, Object> prefs = new HashMap<String, Object>();
		prefs.put("credentials_enable_service", false);
		prefs.put("password_manager_enabled", false);
		Map<String, Object> profile = new HashMap<String, Object>();
		profile.put("password_manager_leak_detection", false);
		prefs.put("profile", profile);
		options.setExperimentalOption("prefs", prefs);
		WebDriver driver = new ChromeDriver(options);
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7)); 
		driver.manage().window().maximize(); driver.get("https://rahulshettyacademy.com/loginpagePractise/"); 
		driver.findElement(By.id("username")).sendKeys("rahulshettyacademy"); 
		driver.findElement(By.cssSelector("input#password")).sendKeys("learning"); 
		driver.findElement(By.cssSelector("input[value='user']")).click();
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(20)); 
		w.until(ExpectedConditions.elementToBeClickable(By.id("okayBtn"))); 
		driver.findElement(By.id("okayBtn")).click(); driver.findElement(By.xpath("//select/option[@value='consult']")).click(); 
		driver.findElement(By.name("terms")).click(); driver.findElement(By.cssSelector("input#signInBtn")).click(); 
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("a[class='nav-link btn btn-primary']")));
		List<WebElement> products = driver.findElements(By.className("card-footer"));
		int i;
		for (i = 0; i < products.size(); i++)
		{
		driver.findElement(By.xpath("//button[text()='Add ']")).click();
		}
		String checkout = driver.findElement(By.xpath("//a[@class='nav-link btn btn-primary']")).getText(); 
		String[] c = checkout.split(" ");
		int noOfProducts = Integer.parseInt(c[2]);
		System.out.println(noOfProducts);
		Assert.assertEquals(noOfProducts, i); 
		}
		}
