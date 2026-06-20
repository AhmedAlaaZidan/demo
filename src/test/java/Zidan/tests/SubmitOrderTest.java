package Zidan.tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Zidan.pageobjects.CartPage;
import Zidan.pageobjects.CheckoutPage;
import Zidan.pageobjects.ConfirmationPage;
import Zidan.pageobjects.OrdersPage;
import Zidan.pageobjects.ProductCatalogue;
import Zidan.testComponents.BaseTest;
import Zidan.data.DataReader;

public class SubmitOrderTest extends BaseTest{
	//String productName="ZARA COAT 3";
	@Test(groups="ErrorHandling",dataProvider="getData")
	public void submitOrder(HashMap<String,String> input)
	{
		ProductCatalogue productCatalogue=landingPage.loginApplication(input.get("email"),input.get("password"));
		
		productCatalogue.addProductToCart(input.get("productName")); 
		//Assert.assertTrue(driver.findElement(By.xpath("//div[@role='alert' and contains(.,'Product Added To Cart')]")).getText().contains("Product Added To Cart"));
		CartPage cartPage=productCatalogue.goToCartPage();
		
		Assert.assertTrue(cartPage.verifyProductDisplay(input.get("productName")));
		
		CheckoutPage checkoutPage=cartPage.checkout();
		
		checkoutPage.selectCountry("Egypt");
		ConfirmationPage confirmationPage=checkoutPage.submitOrder();
		
		Assert.assertTrue(confirmationPage.verifyConfirmationMessage());
	}
	@Test(dependsOnMethods="submitOrder")
	public void orderHistoryTest()
	{
		String productName="ZARA COAT 3";
		ProductCatalogue productCatalogue=landingPage.loginApplication("alaa@ahmed.com","Aa123456++");
		OrdersPage ordersPage= productCatalogue.goToOrdersPage();
		Assert.assertTrue(ordersPage.verifyOrderDisplay(productName));
	}
	@DataProvider
	public Object[][] getData() throws IOException
	{
		List<HashMap<String,String>> data= getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\Zidan\\data\\PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}
	/*public Object[][] getData()
	{
		HashMap<String,String> map1=new HashMap<String,String>();
		map1.put("email","alaa@ahmed.com");
		map1.put("password","Aa123456++");
		map1.put("productName","ZARA COAT 3");
		
		HashMap<String,String> map2=new HashMap<String,String>();
		map2.put("email","zidan@ahmed.com");
		map2.put("password","Aa123456++");
		map2.put("productName","IPHONE 13 PRO");
		return new Object[][] {{m ap1},{map2}};
		//return new Object [][] {{"alaa@ahmed.com","Aa123456++","ZARA COAT 3"},{"zidan@ahmed.com","123456Aa++","IPHONE 13 PRO"}};
	}*/
}
