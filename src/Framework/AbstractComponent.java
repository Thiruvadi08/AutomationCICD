package Framework;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageObjects.OrdersPage;

public class AbstractComponent {
	
    WebDriver driver;
    WebDriverWait w;
    @FindBy(xpath="//button[@routerlink='/dashboard/cart']")
    WebElement cartButton;
    @FindBy(xpath="//button[@routerlink='/dashboard/myorders']")
    WebElement ordersButton;
    @FindBy(xpath="//tr[@class='ng-star-inserted']/td[2]")
    List<WebElement> q;
	public AbstractComponent(WebDriver driver) {
		this.driver=driver;	    
		w=new WebDriverWait(driver,Duration.ofSeconds(5));
		PageFactory.initElements(driver, this);
	}
	public void goToCart() {
		cartButton.click();
	}
	public OrdersPage goToOrderHistory() {
		ordersButton.click();
		OrdersPage orders=new OrdersPage(driver);
		return orders;
	}
	public void visibilityOfElement(By element) {
		w.until(ExpectedConditions.visibilityOfElementLocated(element));
	}
	public void invisibilityOfElement(WebElement element) {
		w.until(ExpectedConditions.invisibilityOf(element));
	}
}
