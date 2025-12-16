package pageObjects;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrdersPage {
	   WebDriver driver;
		public OrdersPage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver, this);
		}
@FindBy(xpath="//tr[@class='ng-star-inserted']/td[2]")
List<WebElement> q;
List<String> m=new ArrayList<String>();
	public Boolean orderHistory(List<String> o) {
		for(int i=0;i<q.size();i++) {
	    	m.add(q.get(i).getText().toUpperCase());
	    }
		Collections.sort(m);
		Boolean match=o.equals(m);
		return match;
		}
	}
