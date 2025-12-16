package Tests;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Test;

import Framework.AbstractComponent;
import TestComponents.BaseTests;
import pageObjects.CartPage;
import pageObjects.ProductPage;


public class ErrorValidationsTest extends BaseTests {
	@Test(groups= {"ErrorHandling"})
	public void invalidLogin() throws IOException {
	   login.Login("ulaganathanthiruvadi@gmail.com","thiruvadi8@");
	   Assert.assertEquals(login.errorMessage(), "Incorrect email or password.");
   }
	
	@Test
	public void productErrorValidation() {
		String productName="ZARA COAT 3";
		login.Login("ulaganathanthiruvadi@gmail.com","Thiruvadi8@");
		AbstractComponent a=new AbstractComponent(driver);
		ProductPage product=new ProductPage(driver);
		product.addProduct(productName);
		a.goToCart();
		CartPage cart=new CartPage(driver);
		Boolean match=cart.verifyProduct("ZARA COAT 33");
		Assert.assertFalse(match);
	}
}

