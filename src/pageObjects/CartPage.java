package pageObjects;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class CartPage {
    WebDriver driver;
    public List<String> a;
	public CartPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(css="ul.cartWrap.ng-star-inserted")
	List<WebElement> productsAdded;
	By productName=By.tagName("h3");
	ProductPage product=new ProductPage(driver);
	@FindBy(css="li button[type='button']")
	WebElement checkoutButton;
	public void cartProducts() {
		
		Actions action=new Actions(driver);
	    action.moveToElement(checkoutButton).click().build().perform(); 
	    
	}
	public List<String> productsAdded(List<String> addedProducts){
		List<String> b=new ArrayList<String>();
		a=addedProducts;
		for(int j=0;j<productsAdded.size();j++) {
		 	   b.add(productsAdded.get(j).findElement(productName).getText());
		 	   System.out.println(b.get(j));
		 	   Assert.assertEquals(a.get(j), b.get(j));
	}
		return b;
	}
    public Boolean verifyProduct(String productName) {
    	Boolean match=productsAdded.stream().anyMatch(s->s.getText().equalsIgnoreCase(productName));
    	return match;
    }
}
