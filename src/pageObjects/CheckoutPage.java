package pageObjects;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import Framework.AbstractComponent;

public class CheckoutPage extends AbstractComponent {
    WebDriver driver;
    public CheckoutPage(WebDriver driver) {
    	super(driver);
    	this.driver=driver;
    	PageFactory.initElements(driver, this);
    }
    @FindBy(css="label[type='text']")
    WebElement emailID;
    @FindBy(xpath="//input[@placeholder='Select Country']")
    WebElement country;
    By searchResults=By.cssSelector("section[class*='ta-results']"); 
    @FindBy(css=".ta-results:nth-of-type(1)")
    WebElement searchedCountry;
    @FindBy(css="a.action__submit")
    WebElement placeOrderButton;
    @FindBy(css="tr[class*='ng-star-inserted'] td[class*=m-3] div[class='title']")
	List<WebElement> productsAdded;
    @FindBy(css="h1.hero-primary")
    WebElement message;
    List<String> b=new ArrayList<String>();
    public String placeOrder(String email) {
    Assert.assertEquals(email,emailID.getText());
    country.sendKeys("india");
    this.visibilityOfElement(searchResults);
    searchedCountry.click();
    placeOrderButton.click();
    String confirmationMessage=message.getText().toUpperCase();
    return confirmationMessage;
    }
    public List<String> productsList(List<String> p){
    for(int i=0;i<productsAdded.size();i++) {
    	b.add(productsAdded.get(i).getText().toUpperCase());
    }
    Collections.sort(b);
    Collections.sort(p);
    Assert.assertEquals(b, p);
    return b;
    }  
}
