package academy.tests;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.AddHasLaunchApp;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import academy.SeleniumFrameworkDesign.CartPage;
import academy.SeleniumFrameworkDesign.CheckOutPage;
import academy.SeleniumFrameworkDesign.LastPage;
import academy.SeleniumFrameworkDesign.LoginPage;
import academy.SeleniumFrameworkDesign.ProductCatalogue;
import academy.TestComponent.BaseTest;

public class SubmitOrderTest extends BaseTest{

	@Test(dataProvider = "getData", groups = "Purchase")
	public  void submitOrders(HashMap<String, String> input) throws InterruptedException, IOException {
		
		

//		LoginPage loginPage = launchApp();
		
		ProductCatalogue productCatalogue = loginPage.loginToApp(input.get("email"), input.get("password"));
		
//		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		List<WebElement> product= productCatalogue.getProductList();
		
		productCatalogue.addToCart(input.get("productName"));
		CartPage cartPage = productCatalogue.clickOnCart();
		
		
//		CartPage cartPage=new  CartPage(driver);
		boolean match = cartPage.VerifyProductInCart(input.get("productName"));
		Assert.assertTrue(match);
		
		CheckOutPage checkOutPage = cartPage.goToCheckOut();
		checkOutPage.typeOption("IND");
		checkOutPage.selectOption("India");
		LastPage lastPage = checkOutPage.placeOrder();
	
		lastPage.validateLast();
		
	}
	
	//Without hashmap
//	@DataProvider
//	public Object[][] getData() {
//		return new Object[][] {{"rashmigomkale@gmail.com", "Rashmi@2804","ADIDAS ORIGINAL"},{"cdc@gmail.com", "Cdc@1234","ZARA COAT 3"}};
//		}
	
//	With Hashmap
//	@DataProvider
//	public Object[][] getData() {
//		HashMap<String, String> map=new HashMap<>();
//		map.put("email", "rashmigomkale@gmail.com");
//		map.put("password", "Rashmi@2804");
//		map.put("productName", "ADIDAS ORIGINAL");
//		
//		HashMap<String, String> map1=new HashMap<>();
//		map1.put("email", "cdc@gmail.com");
//		map1.put("password",  "Cdc@1234");
//		
//		return new Object[][] {{map},{map1}};
//	}
	
	@DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"//src//test//java//academy//data//PurchaseOrder.json");
		return new Object[][] {{data.get(0)},{data.get(1)}};
	}

}
