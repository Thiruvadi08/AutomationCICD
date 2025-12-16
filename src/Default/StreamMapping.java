package Default;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StreamMapping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriver driver = new ChromeDriver();
driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
driver.manage().window().maximize();
List<String> price;
do {
	List<WebElement> veggies=driver.findElements(By.xpath("//tr/td[1]"));
	price=veggies.stream().filter(s->s.getText().contains("Cheese")).map(s->getVeggiesPrice(s)).collect(Collectors.toList());
	price.forEach(a->System.out.println(a));
	if(price.size()<1)
	{
		driver.findElement(By.cssSelector("a[aria-label='Next']")).click();
	}
}while(price.size()<1);
String pageNum=driver.findElement(By.xpath("//li[@class='active']//span")).getText();
System.out.println(pageNum);
	}

public static String getVeggiesPrice(WebElement s) {
	String price=s.findElement(By.xpath("following-sibling::td[1]")).getText();
	return price;
}
}
