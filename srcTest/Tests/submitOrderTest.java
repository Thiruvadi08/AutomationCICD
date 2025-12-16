package Tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import TestComponents.BaseTests;

import pageObjects.CartPage;
import pageObjects.CheckoutPage;
import pageObjects.OrdersPage;
import pageObjects.ProductPage;
public class submitOrderTest extends BaseTests{
	List<String> productsList, orderList;
    @Test(dataProvider="getData",groups= {"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException {
		// TODO Auto-generated method stub
		       login.Login(input.get("email"), input.get("password"));
		       ProductPage product=new ProductPage(driver);
		       //List<String> addedProducts=product.addProducts();
		       product.addProduct(input.get("productName"));
		       //System.out.println(addedProducts.size());
		       CartPage cart=new CartPage(driver);
		       //productsList=cart.productsAdded(addedProducts);
		       Boolean match=cart.verifyProduct(input.get("productName"));
			   Assert.assertFalse(match);
		       cart.cartProducts();
		       CheckoutPage checkout=new CheckoutPage(driver);
		       String confirmationMessage=checkout.placeOrder(input.get("email"));
		       Assert.assertEquals(confirmationMessage, "THANKYOU FOR THE ORDER.");
		       orderList=checkout.productsList(productsList);
		       }
    @Test(dependsOnMethods={"submitOrder"})
	public void orderHistory() {
    	login.Login("ulaganathanthiruvadi107@gmail.com", "Thiruvadi8@");
    	OrdersPage orders=login.goToOrderHistory();
    	Assert.assertTrue(orders.orderHistory(orderList));
		}
    @DataProvider
    public Object[][] getData() throws IOException{
		/*
		 * HashMap<String,String> map=new HashMap<String,String>(); map.put("email",
		 * "ulaganathanthiruvadi107@gmail.com"); map.put("password", "Thiruvadi8@");
		 * map.put("productName", "ZARA COAT 3");
		 * 
		 * HashMap<String,String> map1=new HashMap<String,String>(); map1.put("email",
		 * "ulaganathanthiruvadi108@gmail.com"); map1.put("password", "Thiruvadi8@");
		 * map1.put("productName", "IPHONE 13 PRO");
		 */
    	List<HashMap<String,String>> data=getJsonDataToMap(System.getProperty("user.dir")+"\\srcTest\\Data\\PurchaseOrder.json");
    	return new Object[][] {{data.get(0)}, {data.get(1)}};    	 
    }
}