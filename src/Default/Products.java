package Default;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Products {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("Webdriver.chrome.driver", "C:\\Users\\thiru\\Documents\\Drivers\\chromedriver-win64");
	     WebDriver driver=new ChromeDriver();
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
