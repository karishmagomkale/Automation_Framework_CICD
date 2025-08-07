package academy.TestComponent;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import academy.SeleniumFrameworkDesign.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	protected WebDriver driver;
	protected LoginPage loginPage;
	
	public WebDriver initializeDriver() throws IOException {
		
		Properties prop =new Properties();	
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\java\\academy\\resources\\Global.properties");
		prop.load(fis);
		
		String browserName = System.getProperty("browser") != null 
		        ? System.getProperty("browser") 
		        : prop.getProperty("browser");
//		String browserName = System.getProperty("browser") !=null ? System.getProperty("browser") : prop.getProperty("browser");
		
		if(browserName.contains("chrome")) {
		ChromeOptions options = new ChromeOptions();
		WebDriverManager.chromedriver().setup();// chromedriver will be automatically downloaded based on the version
		
		if(browserName.contains("headless")) {
			options.addArguments("headless");	
			options.addArguments("headless");
			options.addArguments("window-size=1920,1080");
			options.addArguments("--disable-gpu");
			options.addArguments("--disable-infobars");
			options.addArguments("--disable-dev-shm-usage");
			options.addArguments("--no-sandbox");
			options.addArguments("--remote-allow-origins=*");

		}
		driver = new ChromeDriver(options);
		
		}
		
		else if(browserName.equalsIgnoreCase("firefox")) {
			
			System.setProperty("webdriver.gecko.driver", "D:\\Selenium\\SeleniumIntro\\Chromedriver\\geckodriver.exe");
			driver = new ChromeDriver();
			
			}
		else if(browserName.equalsIgnoreCase("edge")) {
			
			System.setProperty("webdriver.edge.driver", "D:\\Selenium\\SeleniumIntro\\Chromedriver\\msedgedriver.exe");
			driver = new ChromeDriver();
			
			}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		return driver;
	}
	
	@BeforeMethod(alwaysRun = true)
	public LoginPage launchApp() throws IOException {
		driver = initializeDriver();
		loginPage= new LoginPage(driver);		
		loginPage.goTo();
		return loginPage;
	}
	
	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		driver.quit();
	}
	
	public List<HashMap<String, String>> getJsonDataToMap(String fileName) throws IOException {
		// read json to string
		String jsonContent = FileUtils.readFileToString(new File(fileName),StandardCharsets.UTF_8);
		
		//String to hashmap - Jackson Databind
		ObjectMapper mapper  = new ObjectMapper();
		List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>() {
		});
		return data;
		
	}
	
	public String getScreenShot(String testCaseName, WebDriver driver) throws IOException {
	    TakesScreenshot ts = (TakesScreenshot) driver;
	    File source = ts.getScreenshotAs(OutputType.FILE);

	    String destPath = System.getProperty("user.dir") + "\\ScreenShot\\" + testCaseName + ".png";
	    File destFile = new File(destPath);

	    FileUtils.copyFile(source, destFile);

	    return destPath;
	}


}
