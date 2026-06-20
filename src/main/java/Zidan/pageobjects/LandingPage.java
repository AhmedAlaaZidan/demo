package Zidan.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Zidan.reusableComponents.ReusableComponents;

public class LandingPage extends ReusableComponents{
	WebDriver driver;
	 public LandingPage(WebDriver driver)
	 {
		 super(driver);
		 this.driver=driver;
		 PageFactory.initElements(driver,this);
	 }
	 @FindBy(id="userEmail")
	 WebElement userEmail;
	 
	 @FindBy(id="userPassword")
	 WebElement userPassword;
	 
	 @FindBy(id="login")
	 WebElement login;
	 
	 @FindBy(css=".toast-message.ng-star-inserted")
	 WebElement message;
	 
	 public ProductCatalogue loginApplication(String email,String password)
	 {
		 userEmail.sendKeys(email);
		 userPassword.sendKeys(password);
		 login.click();
		 ProductCatalogue productCatalogue=new ProductCatalogue(driver);
		 return productCatalogue;
	 }
	 public String getErrorMessage()
	 {
		 waitForElementToAppear(message);
		 return message.getText();
	 }
	 public void goTo()
	 {
		 driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	 }
	 
}
