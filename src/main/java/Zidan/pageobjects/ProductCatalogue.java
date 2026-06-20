package Zidan.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Zidan.reusableComponents.ReusableComponents;

public class ProductCatalogue extends ReusableComponents{
	WebDriver driver;
	 public ProductCatalogue(WebDriver driver)
	 {
		 super(driver);
		 this.driver=driver;
		 PageFactory.initElements(driver,this);
	 }
	 @FindBy(className="offset-md-0")
	 List<WebElement> products;
	 By product=By.className("offset-md-0");
	 By ProductAddToCart = By.cssSelector("button:last-of-type");
	 By successAlert=By.xpath("//div[@role='alert' and contains(.,'Product Added To Cart')]");
	 By loader=By.cssSelector(".ng-animating");
	 public List<WebElement> getProductList()
	 {
		 waitForElementToAppear(product);
		 return products;
	 }
	 
	 public WebElement getProductByName(String productName)
	 {
		 return getProductList().stream().filter(s->s.findElement(By.tagName("b")).getText().equals(productName)).findFirst().orElse(null);	
	 }
	
	 public void addProductToCart(String productName)
	 {
		 getProductByName(productName).findElement(ProductAddToCart).click();
		 waitForElementToAppear(successAlert);
		 //waitForElementToDisappear(loader);
	 }
}
