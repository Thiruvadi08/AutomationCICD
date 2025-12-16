package pageObjects;


import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import Framework.AbstractComponent;

public class ProductPage extends AbstractComponent {
	WebDriver driver;
	public ProductPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(css="div[class*='col-md-6'] div[class='card']")
	List<WebElement> products;
	List<String> a=new ArrayList<String>();
    int i;
    By toastMessage=By.id("toast-container");
    By productTitle =By.tagName("b");
    @FindBy(tagName="ngx-spinner")
    WebElement spinner;
    By addToCart=By.cssSelector("div.card-body button:last-of-type");
    @FindBy(xpath="//button[@routerlink='/dashboard/cart']//label")
    WebElement cartCount;
    @FindBy(xpath="//div[@class='card-body']/h5/b")
    List<WebElement> product;
    public List<String> addProducts() {
    for(i=0;i<products.size();i++) {
 	   a.add(products.get(i).findElement(productTitle).getText());
 	   System.out.println(a.get(i));
 	   products.get(i).findElement(addToCart).click();
 	   visibilityOfElement(toastMessage);
 	   invisibilityOfElement(spinner);
    }
    Assert.assertEquals(String.valueOf(i),cartCount.getText());
    goToCart();
    return a;
}
    public void addProduct(String productName) {
    	WebElement prod=products.stream().filter(s->s.findElement(productTitle).getText().equals(productName)).findFirst().orElse(null);
    	prod.findElement(addToCart).click();
    	visibilityOfElement(toastMessage);
    	invisibilityOfElement(spinner);
    	goToCart();
    }
}
