package Default;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Streams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\thiru\\Documents\\Drivers\\chromedriver-win64\\chromedriver.exe");
     WebDriver driver=new ChromeDriver();
     driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
     driver.manage().window().maximize();
     driver.findElement(By.cssSelector("input[type='search']")).sendKeys("berry");
     List<WebElement> products=driver.findElements(By.xpath("//tr/td[1]"));
     List<String> productsName=products.stream().filter(p->p.getText().contains("berry")).map(p->p.getText()).collect(Collectors.toList());
     productsName.forEach(s->System.out.println(s));
     Assert.assertEquals(products.size(), productsName.size());
     driver.close();
	}

}
