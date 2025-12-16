package Default;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class JavaScriptExecutorDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
     System.setProperty("webdriver.chrome.driver", "C:\\Users\\thiru\\Documents\\Drivers\\chromedriver-win64\\chromedriver.exe");
     WebDriver driver=new ChromeDriver();
     driver.manage().window().maximize();
     driver.get("https://rahulshettyacademy.com/AutomationPractice/");
     JavascriptExecutor js=(JavascriptExecutor)driver;
     js.executeScript("window.scrollBy(0,500)");
     Thread.sleep(3000);
     js.executeScript("document.querySelector('.tableFixHead').scrollTop=500");
     List <WebElement> amount=driver.findElements(By.cssSelector("div.tableFixHead td:nth-child(4)"));
     int totalAmountExpected=Integer.parseInt(driver.findElement(By.className("totalAmount")).getText().split(":")[1].trim());
     int totalAmountActual=0;
     for(int i=0;i<amount.size();i++)
     {
    	 String s=amount.get(i).getText();
    	 int a=Integer.parseInt(s);
    	 totalAmountActual=totalAmountActual+a;
     }
     Assert.assertEquals(totalAmountActual, totalAmountExpected);
     System.out.println(totalAmountActual);
	}

}
