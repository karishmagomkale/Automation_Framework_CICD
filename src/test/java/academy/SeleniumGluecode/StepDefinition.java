package academy.SeleniumGluecode;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import academy.SeleniumFrameworkDesign.CartPage;
import academy.SeleniumFrameworkDesign.CheckOutPage;
import academy.SeleniumFrameworkDesign.LastPage;
import academy.SeleniumFrameworkDesign.LoginPage;
import academy.SeleniumFrameworkDesign.ProductCatalogue;
import academy.TestComponent.BaseTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinition extends BaseTest{
	
	public LoginPage loginPage;
	public ProductCatalogue productCatalogue;
	public LastPage lastPage;
	
	@Given("Landing on the Ecommerce webpage")
	public void Landing_on_the_Ecommerce_webpage() throws IOException {
		loginPage = launchApp();
	}
	
	@Given ("^Logged in with usernmae (.+) and password (.+)$")
	public void Logged_in_with_usernmae_and_password(String username,String password) {
		productCatalogue = loginPage.loginToApp(username, password);
	}
	
	@When("^I add product (.+) to cart$")
	public void Add_product_to_cart(String productName) throws InterruptedException {
		List<WebElement> product= productCatalogue.getProductList();		
		productCatalogue.addToCart(productName);
	}
	
	@And ("^Checkout (.+) and submit the order$")
	public void checkout_and_submit_order(String productName) {
		CartPage cartPage = productCatalogue.clickOnCart();
		boolean match = cartPage.VerifyProductInCart(productName);
		Assert.assertTrue(match);
		
		CheckOutPage checkOutPage = cartPage.goToCheckOut();
		checkOutPage.typeOption("IND");
		checkOutPage.selectOption("India");
		lastPage = checkOutPage.placeOrder();
	}
	
	@Then ("Validate the Last Page")
	public void Validate_the_Last_Page() {
		lastPage.validateLast();
		tearDown();
	}
	
	@Then ("{string} message is displayed")
	public void message_is_displayed(String msg) {
		Assert.assertEquals(msg, loginPage.getErrorMessage());
	}

}
