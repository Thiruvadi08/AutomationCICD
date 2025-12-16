package Default;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class HandleSSLErrors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EdgeOptions options=new EdgeOptions();
	    options.setAcceptInsecureCerts(true);
		System.setProperty("webdriver.edge.driver", "C:\\Users\\thiru\\Documents\\Drivers\\msedgedriver.exe");
	      WebDriver driver = new EdgeDriver(options);
	      driver.manage().window().maximize();
	      driver.get("https://expired.badssl.com/");
	      System.out.println(driver.getTitle());
	}

}
