package Default;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
public class WindowHandles {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("Webdriver.chrome.driver", "C:\\Users\\thiru\\Documents\\Drivers\\chromedriver-win64");
	     ChromeDriver driver=new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get("https://rahulshettyacademy.com/loginpagePractise/");
	     driver.findElement(By.className("blinkingText")).click();
	     Set <String> windows=driver.getWindowHandles();
	     Iterator <String> it=windows.iterator();
	     String parentId=it.next();
	     String childId=it.next();
	     System.out.println(parentId+"\n"+childId);
	     driver.switchTo().window(childId);
	     //WebDriverWait w= new WebDriverWait(driver,Duration.ofSeconds(3));
	     //w.until(ExpectedConditions.elementToBeClickable(By.className("login-btn")));
	     String emailId=driver.findElement(By.xpath("//p[@class='im-para red']")).getText().split("at")[1].split(" ")[1];
	     System.out.println(emailId);
	     driver.switchTo().window(parentId);
	     driver.findElement(By.id("username")).sendKeys(emailId);
	}

}
