package Default;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\thiru\\Documents\\Drivers\\chromedriver-win64\\chromedriver.exe");
	     WebDriver driver=new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	     JavascriptExecutor js=(JavascriptExecutor)driver;
	     js.executeScript("window.scrollBy(0,600)");
	     int noOfRows=driver.findElements(By.cssSelector("table[name='courses'] tr")).size();
	     int noOfColumns=driver.findElements(By.xpath("//table[@name='courses']/tbody/tr/th")).size();
	     System.out.println(noOfRows);
	     System.out.println(noOfColumns);
	     List <WebElement> row2=driver.findElements(By.xpath("//table[@name='courses']/tbody/tr[3]/td"));
	     for(int i=0;i<row2.size();i++)
	     {
	    	 System.out.println(row2.get(i).getText());
	     }
	}
}
