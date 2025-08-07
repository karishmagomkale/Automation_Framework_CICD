package academy.SeleniumFrameworkDesign;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import academy.AbstractComponent.AbstractComponent;

public class CheckOutPage extends AbstractComponent{
	
	WebDriver driver;
	
	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@placeholder='Select Country']")
	WebElement sendOption;
	
	@FindBy(xpath = "//span[@class='ng-star-inserted']")
	List<WebElement> listOptions;
	
	@FindBy(xpath = "//a[contains(@class,'btnn action__submit')]")
	WebElement placeOrderBtn;
	
	public void typeOption(String value) {
		sendOption.sendKeys(value);
	}
	
	public void selectOption(String value) {
		for(WebElement ls : listOptions) {
			System.out.println(ls.getText());
			if(ls.getText().equalsIgnoreCase(value)) {
				ls.click();
				break;
			}
		}
	}
	
	public LastPage placeOrder() {
		scrollAndClick(placeOrderBtn);
		return new LastPage(driver);
	}
	

}
