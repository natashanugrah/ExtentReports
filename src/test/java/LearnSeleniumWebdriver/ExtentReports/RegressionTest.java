package LearnSeleniumWebdriver.ExtentReports;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

// import LearnSeleniumWebdriver.pageobjects.LandingPage;
// import io.github.bonigarcia.wdm.WebDriverManager;

public class RegressionTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String productName = "ZARA COAT 3";
		
		// to invoke webdriver without having the chrome driver
		// WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client");
		
		
		// Login to your account
		// LandingPage lp = new LandingPage(driver);
		driver.get("https://rahulshettyacademy.com/client");
		driver.findElement(By.id("userEmail")).sendKeys("haena@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Haena123");
		driver.findElement(By.id("login")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		// Use explicit wait so the toast message (or all the product first) is appeared on the screen
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		
		// List all product, iterate the products by Java Stream
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		// products.stream().distinct().sorted().collect(Collectors.toList());
		// the logic: we pushed into stream and it will iterate, every item in product is retrieved to get the text method
		// use filter to matches with multiple results
		WebElement prod = products.stream().filter(product -> product.findElement(By.cssSelector("b"))
				.getText().equals(productName))
				.findFirst().orElse(null);
		
		// findFirst() means whatever your results get, just return the first one
		// orElse return nothing
		
		prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		
		

		// Use explicit wait so the toast message is appeared on the screen
		// visibilityOf => you don't need send the webElement, just the locator (By.cssSelector ....)
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
		// class name for loading icon disappeared after add to cart: ng-animating
		// invisibilityOf => you need to send web element (driver.findElement ...) 
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating")))); 
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();	
		
		
		List <WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		Boolean match = cartProducts.stream().anyMatch(cartProduct -> cartProduct.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match); // if the item is present on cartProduct, then the match will return true.
	// 	Thread.sleep(6000);
		// driver.findElement(By.cssSelector(".totalRow button")).click();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement button = driver.findElement(By.cssSelector(".totalRow button"));
		js.executeScript("arguments[0].click();", button);


		
		// handle the dropdown -> click on place order -> go to conf page -> grab order rating
		
		
//		List <WebElement>country = driver.findElements(By.cssSelector(".form-group"));
//		Boolean ctrs = country.stream().anyMatch(countries -> countries.equals("nesia"));
//		Assert.assertTrue(ctrs);
		
		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.cssSelector("input[placeholder='Select Country']")), "Ind").build().perform();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
	//	driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]"));
		WebElement dropList = driver.findElement(By.xpath("(//button[contains(@class, 'ta-item')])[3]"));
		js.executeScript("arguments[0].click();", dropList);
//		driver.findElement(By.cssSelector(".action__submit"));
		
		WebElement btn2 = driver.findElement(By.cssSelector(".btnn.action__submit"));
		js.executeScript("arguments[0].click();", btn2);
		
		String confirmationMessage = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertEquals(confirmationMessage, "THANKYOU FOR THE ORDER.");
	}

}
