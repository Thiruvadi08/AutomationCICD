package Default;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Assignment8 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
      System.setProperty("webdriver.chrome.driver", "C:\\Users\\thiru\\Documents\\Drivers\\chromedriver-win64\\chromedriver.exe");
      WebDriver driver = new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://rahulshettyacademy.com/AutomationPractice/");
      Actions a=new Actions(driver);
      a.click(driver.findElement(By.xpath("//input[@placeholder='Type to Select Countries']"))).sendKeys("uni").build().perform();
      Thread.sleep(2000);
      a.keyDown(driver.findElement(By.xpath("//li[@class='ui-menu-item']//div[text()='United Kingdom (UK)']")),Keys.DOWN).build().perform();
      System.out.println(driver.findElement(By.xpath("//input[@placeholder='Type to Select Countries']")).getAttribute("value"));
	}
}
