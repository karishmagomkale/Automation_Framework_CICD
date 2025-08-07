package academy.SeleniumFrameworkDesign;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import academy.AbstractComponent.AbstractComponent;

public class ProductCatalogue extends AbstractComponent{
	WebDriver driver;
	public ProductCatalogue(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//div[contains(@class,'mb-3')]")
	List<WebElement> products;
	
	@FindBy(css=".ng-animating")
	WebElement spinner;
	
	@FindBy(xpath = "//button[contains(@routerlink,'cart')]")
	WebElement cartBtn;
	
	By prod = By.xpath("//div[contains(@class,'mb-3')]");
	By addToCart = By.xpath(".//button[normalize-space()='Add To Cart']");
	By toastMessage = By.cssSelector("#toast-container");
	
	public List<WebElement> getProductList() {		
		waitUntilElementAppear(prod);
		return products;
		
	}
	
	public WebElement getProductName(String productName) {
//		for(WebElement item:getProductList()) {
//		String text = item.findElement(By.xpath(".//b")).getText();
//		System.out.println(text);
//		if(text.contains(productName)) {
//			item.findElement(By.xpath(".//button[2]")).click();//.//button[normalize-space()='Add To Cart']
//		}
//			
//	}
		WebElement item = getProductList().stream().filter(s->s.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		return item;
	}
	
	public void addToCart(String productName) throws InterruptedException {
		getProductName(productName).findElement(addToCart).click();
//		waitUntilElementAppear(toastMessage);
//		waitUntilElementDisappear(spinner);
		// its there application issue
		Thread.sleep(1000);
	}
	
	public CartPage clickOnCart() {
		waitUntilElementClickable(cartBtn);
		cartBtn.click();
		return new CartPage(driver);
	}

}
