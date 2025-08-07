package academy.SeleniumFrameworkDesign;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import academy.AbstractComponent.AbstractComponent;

public class CartPage extends AbstractComponent{
	WebDriver driver;
	public CartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	


	@FindBy(xpath = "//div[@class='cartSection']/h3")
	List<WebElement> cartProduct;
	
	@FindBy(xpath = "//li[@class='totalRow']/button")
	WebElement checkOutBtn;
	
	
	public boolean VerifyProductInCart(String productName) {
		boolean ress=cartProduct.stream().anyMatch(cartItem->cartItem.getText().equals(productName));
		return ress;
	}
	
	public CheckOutPage goToCheckOut() {
		checkOutBtn.click();
		return new CheckOutPage(driver);
	}

}
