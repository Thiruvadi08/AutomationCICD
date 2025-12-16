package stepDefinitions;

import java.io.IOException;
import java.util.List;
import org.testng.Assert;

import TestComponents.BaseTests;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.CartPage;
import pageObjects.CheckoutPage;
import pageObjects.ProductPage;

public class StepDefinitionImpl extends BaseTests {
	List<String> productsList, orderList;
	public String confirmationMessage;
	@Given("I landed on Ecommerce page")
	public void I_landed_on_Ecommerce_page() throws IOException {
		launchBrowser();
	}
    @Given("^Logged in with (.+) and (.+)$")
    public void Logged_in_with_username_password(String email, String password) {
    	login.Login(email, password);
    }
    @When("^I add a (.+) to cart$")
    public void I_add_a_product_to_cart(String productName) {
    	ProductPage product=new ProductPage(driver);
	       product.addProduct(productName);
	       CartPage cart=new CartPage(driver);
	       Boolean match=cart.verifyProduct(productName);
		   Assert.assertFalse(match);
	       cart.cartProducts();
    }
    @And("^Checkout (.+) and submit the order$")
    public void Checkout_and_submit_the_order(String email) {
	       CheckoutPage checkout=new CheckoutPage(driver);
	       confirmationMessage=checkout.placeOrder(email);
    }
    @Then("{string} message displayed on confirmation page")
    public void order_message_displayed_on_confirmation_page(String string) {
    	Assert.assertEquals(string, confirmationMessage);
    	driver.close();
    }
    @Then("{string} message displayed on login page")
    public void errorMessageValidation(String string){
 	   Assert.assertEquals(login.errorMessage(), string);
 	   driver.close();
    }
}
