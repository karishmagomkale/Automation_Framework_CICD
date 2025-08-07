package academy.SeleniumFrameworkDesign;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import academy.AbstractComponent.AbstractComponent;

public class LastPage extends AbstractComponent{
	WebDriver driver;
	public LastPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//tr/td/label[@class='ng-star-inserted']")
	List<WebElement> productId;
	
	By element = By.xpath("//h1[@class='hero-primary']");
	
	public void validateLast() {
		waitUntilElementAppear(element);
		productId.stream().forEach(id->System.out.println(id.getText()));
	}
	

}
