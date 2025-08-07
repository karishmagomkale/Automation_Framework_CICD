package academy.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Adding comment
		WebDriverManager.chromedriver().setup();// chromedriver will be automatically downloaded based on the version
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		String productName="ADIDAS ORIGINAL";
		
		driver.get("https://rahulshettyacademy.com/client/");
		driver.findElement(By.id("userEmail")).sendKeys("rashmigomkale@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Rashmi@2804");
		driver.findElement(By.id("login")).click();
		
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'mb-3')]")));
		
		List<WebElement>product = driver.findElements(By.xpath("//div[contains(@class,'mb-3')]"));
		
		//Normal
//		for(WebElement item:product) {
//			String text = item.findElement(By.xpath(".//b")).getText();
//			System.out.println(text);
//			if(text.contains(productName)) {
//				item.findElement(By.xpath(".//button[2]")).click();//.//button[normalize-space()='Add To Cart']
//			}
//				
//		}
		
		// With using Stream
		WebElement item = product.stream().filter(s->s.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		item.findElement(By.xpath(".//button[normalize-space()='Add To Cart']")).click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
		
		WebElement cartBtn = driver.findElement(By.xpath("//button[contains(@routerlink,'cart')]"));
		wait.until(ExpectedConditions.elementToBeClickable(cartBtn)).click();

		
		List<WebElement> cartProduct = driver.findElements(By.xpath("//div[@class='cartSection']/h3"));
		
		//Normal
//		boolean res;
//		for(WebElement cartItem:cartProduct) {
//			if(cartItem.getText().equals(productName)) {
//				res=true;
//				Assert.assertTrue(res);
//			}
//		}
		//With stream
		boolean ress=cartProduct.stream().anyMatch(cartItem->cartItem.getText().equals(productName));
		Assert.assertTrue(ress);
		
		
		driver.findElement(By.xpath("//li[@class='totalRow']/button")).click();
		
		driver.findElement(By.xpath("//input[@placeholder='Select Country']")).sendKeys("IND");
		
		List<WebElement> list= driver.findElements(By.xpath("//span[@class='ng-star-inserted']"));
		for(WebElement ls : list) {
			System.out.println(ls.getText());
			if(ls.getText().equalsIgnoreCase("India")) {
				ls.click();
				break;
			}
		}
		
		
		WebElement placeOrderBtn = driver.findElement(By.xpath("//a[contains(@class,'btnn action__submit')]"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", placeOrderBtn);
		//wait.until(ExpectedConditions.elementToBeClickable(placeOrderBtn)).click();
		

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[@class='hero-primary']")));
		List<WebElement> productId = driver.findElements(By.xpath("//tr/td/label[@class='ng-star-inserted']"));
		productId.stream().forEach(id->System.out.println(id.getText()));
		
		driver.quit();
		
	}

}
