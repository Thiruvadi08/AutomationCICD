package Default;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Assignment6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\thiru\\Documents\\Drivers\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		String value = driver.findElement(By.xpath("//label[@for='benz']")).getText();
		driver.findElement(By.xpath("//label[normalize-space()='" + value + "']/input")).click();
		driver.findElement(By.xpath("//select/option[text()='" + value + "']")).click();
		driver.findElement(By.cssSelector("input[placeholder='Enter Your Name']")).sendKeys(value);
		driver.findElement(By.id("alertbtn")).click();
		String alertText = driver.switchTo().alert().getText().split(",")[0].split(" ")[1];
		System.out.println(alertText);
		Assert.assertEquals(alertText, value);
		driver.switchTo().alert().accept();
	}

}
