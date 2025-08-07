package academy.tests;

import java.io.IOException;
import java.time.Duration;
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
import org.testng.annotations.Test;

import academy.SeleniumFrameworkDesign.CartPage;
import academy.SeleniumFrameworkDesign.CheckOutPage;
import academy.SeleniumFrameworkDesign.LastPage;
import academy.SeleniumFrameworkDesign.LoginPage;
import academy.SeleniumFrameworkDesign.ProductCatalogue;
import academy.TestComponent.BaseTest;
import academy.TestComponent.Retry;

public class ErrorValidation extends BaseTest{

	@Test(groups = {"ErrorHandling"},retryAnalyzer = Retry.class)
	public  void LoginErrorValidation() throws InterruptedException, IOException {
		// TODO Auto-generated method stub
		
				
		loginPage.loginToApp("rashmigomkale@gmail.com", "Rashmi@28");		
		Assert.assertEquals("Incorrect email or password.", loginPage.getErrorMessage());
       
		
		
	}
//	@Test
//	public  void ProductErrorValidation() throws InterruptedException, IOException {
//		
//		String productName="ADIDAS ORIGINAL 1";
//		ProductCatalogue productCatalogue = loginPage.loginToApp("cdc@gmail.com", "Cdc@1234");
//	
//		List<WebElement> product= productCatalogue.getProductList();
//		
//		productCatalogue.addToCart(productName);
//		CartPage cartPage = productCatalogue.clickOnCart();
//		
//		boolean match = cartPage.VerifyProductInCart(productName);
//		Assert.assertTrue(match);
//
//		
//	}

}
