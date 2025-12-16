package Default;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("Webdriver.chrome.driver", "C:\\Users\\thiru\\Documents\\Drivers\\chromedriver-win64");
	     ChromeDriver driver=new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get("https://rahulshettyacademy.com/angularpractice/");
	     driver.findElement(By.name("name")).sendKeys("Thiruvadi Ulaganathan S");
	     driver.findElement(By.name("email")).sendKeys("thiruvadiulaganathan@gmail.com");
	     driver.findElement(By.id("exampleInputPassword1")).sendKeys("Thiruvadi8@");
	     driver.findElement(By.xpath("//input[@type='checkbox']")).click();
	     driver.findElement(By.cssSelector("select option:nth-child(1)")).click();
	     driver.findElement(By.xpath("//div/input[@class='form-check-input']")).click();
	     driver.findElement(By.id("inlineRadio2")).click();
	     driver.findElement(By.name("bday")).sendKeys("08-08-1999");
	     driver.findElement(By.cssSelector("input[type='submit']")).click();
	     }

}
