package Default;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Calender {
	public static void main(String[] args) throws InterruptedException {
			// TODO Auto-generated method stub
			System.setProperty("Webdriver.chrome.driver", "C:\\Users\\thiru\\Documents\\Drivers\\chromedriver-win64");
		     ChromeDriver driver=new ChromeDriver();
		     driver.manage().window().maximize();
		     driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		     driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXTaction")).click();
		     //driver.findElement(By.xpath("//a[@value='CJB']")).click();
		     driver.findElement(By.xpath("//div[@id='ctl00_mainContent_ddl_originStation1_CTNR'] //a[@value='CJB']")).click();
		     Thread.sleep(1000);
		     //driver.findElement(By.xpath("(//a[@value='GOI'])[2]")).click();
		     //div[@id='ctl00_mainContent_ddl_originStation1_CTNR'] //a[@value='MAA']
		     driver.findElement(By.xpath("//div[@id='ctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='MAA']")).click();
		     System.out.println(driver.findElement(By.xpath("//input[@id='ctl00_mainContent_rbtnl_Trip_0']")).isSelected());
		     Assert.assertTrue(driver.findElement(By.xpath("//div[@id='Div1']")).getDomAttribute("style").contains("0.5"));
		     driver.findElement(By.xpath("//input[@id='ctl00_mainContent_rbtnl_Trip_1']")).click();
		     System.out.println(driver.findElement(By.xpath("//input[@id='ctl00_mainContent_rbtnl_Trip_1']")).isSelected());
		     Assert.assertTrue(driver.findElement(By.xpath("//div[@id='Div1']")).getDomAttribute("style").contains("1"));
		     driver.close();
		}
	}


