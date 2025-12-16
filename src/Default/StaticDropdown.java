package Default;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class StaticDropdown {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   System.setProperty("Webdriver.chrome.driver", "C:\\Users\\thiru\\Documents\\Drivers\\chromedriver-win64");
		     ChromeDriver driver=new ChromeDriver();
		     driver.manage().window().maximize();
		     driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		     WebElement staticDropdown=driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		     Select dropdown=new Select(staticDropdown);
		     dropdown.selectByIndex(2);
		     String selected1=dropdown.getFirstSelectedOption().getText();
		     Assert.assertEquals(selected1, "AED");
		     dropdown.selectByValue("USD");
		     String selected2=dropdown.getFirstSelectedOption().getText();
		     Assert.assertEquals(selected2, "USD");
	}

}
