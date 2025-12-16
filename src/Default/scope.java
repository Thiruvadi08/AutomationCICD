package Default;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class scope {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
    System.setProperty("webdriver.chrome.driver", "C:\\Users\\thiru\\Documents\\Drivers\\chromedriver-win64\\chromedriver.exe");
    WebDriver driver=new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://rahulshettyacademy.com/AutomationPractice/");
    System.out.println(driver.findElements(By.tagName("a")).size()); //finding the number of links in a web page
    WebElement footerdriver=driver.findElement(By.id("gf-BIG")); //limiting webdriver scope to footer section
    System.out.println(footerdriver.findElements(By.tagName("a")).size());
    WebElement dcdriver=driver.findElement(By.xpath("//table[@class='gf-t']//td[1]")); //limiting webdriver scope to the 1st column of footer section
    System.out.println(dcdriver.findElements(By.tagName("a")).size());
    String clickOnTab=Keys.chord(Keys.CONTROL, Keys.ENTER);
    //click on each link in the 1st column of footer and get the title of each tab
   for(int i=1;i<dcdriver.findElements(By.tagName("a")).size();i++)
   {
	   dcdriver.findElements(By.tagName("a")).get(i).sendKeys(clickOnTab);
       Thread.sleep(5000L);
   }
   Set <String> windows=driver.getWindowHandles();
   Iterator <String> it=windows.iterator();
       while(it.hasNext()){
    	   driver.switchTo().window(it.next());
    	   System.out.println(driver.getTitle());
       }
	   
   }
	}
