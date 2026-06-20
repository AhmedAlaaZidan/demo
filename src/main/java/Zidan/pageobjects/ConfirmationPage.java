package Zidan.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Zidan.reusableComponents.ReusableComponents;

public class ConfirmationPage  extends ReusableComponents{
	WebDriver driver;
	 public ConfirmationPage(WebDriver driver)
	 {
		 super(driver);
		 this.driver=driver;
		 PageFactory.initElements(driver,this);
	 }
	 @FindBy(css=".hero-primary")
	 WebElement ConfirmationMessage;
	 By ConfirmationMessageBy=By.cssSelector(".hero-primary");
	 public Boolean verifyConfirmationMessage()
	 {
		 waitForElementToAppear(ConfirmationMessageBy);
		 return ConfirmationMessage.getText().contains("THANKYOU FOR THE ORDER.");
	 }
}
