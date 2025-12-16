package Default;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class e2e {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("Webdriver.chrome.driver", "C:\\Users\\thiru\\Documents\\Drivers\\chromedriver-win64");
	     ChromeDriver driver=new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
	     driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).click();
	     driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXTaction")).click();
	     driver.findElement(By.xpath("//div[@id='ctl00_mainContent_ddl_originStation1_CTNR'] //a[@value='DEL']")).click();
	     Thread.sleep(1000);
	     driver.findElement(By.xpath("//div[@id='ctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='MAA']")).click();
	     driver.findElement(By.className("ui-datepicker-current-day")).click();
	     Assert.assertTrue(driver.findElement(By.xpath("//div[@class='picker-second']")).getDomAttribute("style").contains("0.5"));
	     driver.findElement(By.id("ctl00_mainContent_chk_friendsandfamily")).click();
	     driver.findElement(By.id("divpaxinfo")).click();
	     Thread.sleep(1000);
	     for(int i=0;i<2;i++) {
	    	 driver.findElement(By.id("hrefIncAdt")).click();
	     }
	     driver.findElement(By.id("hrefIncChd")).click();
	     driver.findElement(By.xpath("//input[@value='Done']")).click();
	     driver.findElement(By.cssSelector("input[value='Search']")).click();
	}

}
