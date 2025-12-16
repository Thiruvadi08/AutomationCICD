package Default;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class ImplicitWait {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("Webdriver.chrome.driver", "C:\\Users\\thiru\\Documents\\Drivers\\chromedriver-win64");
	     WebDriver driver=new ChromeDriver();
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	     driver.manage().window().maximize();
	     driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
	     Thread.sleep(3000);
	     List <WebElement> products=driver.findElements(By.cssSelector("h4.product-name"));
	    /* for(int i=1;i<=products.size();i++)
	     {
	    	 if(products.get(i).getText().contains("Cucumber")) {
	    	 driver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click();
	    	 break;
	     }
	     }*/
	     String[] itemsNeeded= {"Brocolli","Cucumber","Brinjal"};
	     Products p=new Products();
	     p.itemsNeeded(driver,products,itemsNeeded);
	     driver.findElement(By.cssSelector("a.cart-icon")).click();
	     driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
	     driver.findElement(By.className("promoCode")).sendKeys("rahulshettyacademy");
	     driver.findElement(By.cssSelector("button.promoBtn")).click();
	     Assert.assertEquals(driver.findElement(By.xpath("//span[@class='promoInfo']")).getText(), "Code applied ..!");
	     Assert.assertEquals(driver.findElement(By.xpath("//span[@class='discountPerc']")).getText(), "10%");
	}
	public void itemsNeeded(WebDriver driver,List <WebElement> products,String[] itemsNeeded)
	{
	     for(int i=0;i<products.size();i++)
	     {
	    	 String name=products.get(i).getText();
	    	 String[] productN=name.split("-");
	    	 String productName=productN[0].trim();
	    	 List itemsNeededList=Arrays.asList(itemsNeeded);
	    	 if(itemsNeededList.contains(productName))
	    	 {
	    		 //System.out.println(productName);
	    		 driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
	    	 }
	     }
	}
	}

