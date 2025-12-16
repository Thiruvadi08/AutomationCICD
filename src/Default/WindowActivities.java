package Default;

import org.openqa.selenium.chrome.ChromeDriver;

public class WindowActivities {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     System.setProperty("Webdriver.chrome.driver", "C:\\Users\\thiru\\Documents\\Drivers\\chromedriver-win64");
     ChromeDriver driver=new ChromeDriver();
     driver.manage().window().maximize();
     driver.get("https://www.google.com");
     driver.navigate().to("https://rahulshettyacademy.com/locatorspractice");
     driver.navigate().back();
     //driver.navigate().forward();
	}

}
