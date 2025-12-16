package Default;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestiveDropdowns {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("Webdriver.chrome.driver", "C:\\Users\\thiru\\Documents\\Drivers\\chromedriver-win64");
	     ChromeDriver driver=new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
	     driver.findElement(By.id("autosuggest")).sendKeys("Ind");
	     Thread.sleep(2000);
	     List <WebElement> countries=driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
	     for(WebElement country: countries) {
	    	 if(country.getText().equalsIgnoreCase("India")) {
	    		 country.click();
	    		 break;
	    	 }
	     }
	}

}
