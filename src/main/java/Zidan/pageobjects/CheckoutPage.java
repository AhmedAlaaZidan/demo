package Zidan.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import Zidan.reusableComponents.ReusableComponents;

public class CheckoutPage extends ReusableComponents{
	WebDriver driver;
	String countryName;
	 public CheckoutPage(WebDriver driver)
	 {
		 super(driver);
		 this.driver=driver;
		 PageFactory.initElements(driver,this);
	 }

	 By countryListBy=By.cssSelector(".ta-results");
	 @FindBy(css="[placeholder='Select Country']")
	 WebElement country;
	 @FindBy(css=".action__submit")
	 WebElement submit;
	 
	public void selectCountry(String countryName)
	{
		this.countryName=countryName;
		new Actions(driver).sendKeys(country,countryName).perform();
		waitForElementToAppear(countryListBy);
		driver.findElement(countryBy(countryName)).click();
	}
	 
	public ConfirmationPage submitOrder()
	{
		submit.click();
		return new ConfirmationPage(driver);
	}
	
	public By countryBy(String countryName)
	{
		return By.xpath("//span[contains(text(),'"+countryName+"')]/parent::button");
	}
	 
}
