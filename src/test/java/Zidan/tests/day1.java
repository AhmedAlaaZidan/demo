package Zidan.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class day1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String productName="ZARA COAT 3";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.findElement(By.id("userEmail")).sendKeys("alaa@ahmed.com");
		driver.findElement(By.id("userPassword")).sendKeys("Aa123456++");
		driver.findElement(By.id("login")).click();
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("offset-md-0")));
		List<WebElement> products=driver.findElements(By.className("offset-md-0"));
		WebElement selected=products.stream().filter(s->s.findElement(By.tagName("b")).getText().equals(productName)).findFirst().orElse(null);
		selected.findElement(By.cssSelector("button:last-of-type")).click();
		//driver.findElement(By.xpath("//b[text()='ZARA COAT 3']/parent::h5/following-sibling::button[2]")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@role='alert' and contains(.,'Product Added To Cart')]")));
		Assert.assertTrue(driver.findElement(By.xpath("//div[@role='alert' and contains(.,'Product Added To Cart')]")).getText().contains("Product Added To Cart"));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
		driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cartSection h3")));
		List<WebElement> cartProduct=driver.findElements(By.cssSelector(".cartSection h3"));
		Assert.assertTrue(cartProduct.stream().anyMatch(s->s.getText().equalsIgnoreCase("ZARA COAT 3")));
		driver.findElement(By.cssSelector(".totalRow button")).click();
		new Actions(driver).sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")),"egy").perform();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
		driver.findElement(By.xpath("//span[contains(text(),'Egypt')]/parent::button")).click();
		driver.findElement(By.cssSelector(".action__submit")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".hero-primary")));
		Assert.assertTrue(driver.findElement(By.cssSelector(".hero-primary")).getText().contains("THANKYOU FOR THE ORDER."));
		driver.close();
	}

}
