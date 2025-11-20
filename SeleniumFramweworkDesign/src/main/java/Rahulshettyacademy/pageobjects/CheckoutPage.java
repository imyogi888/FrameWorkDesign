package Rahulshettyacademy.pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Rahulshettyacademy.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {
WebDriver driver;
	
	public CheckoutPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	

	
	@FindBy(xpath="//input[@placeholder='Select Country")
	WebElement country;
	
	@FindBy(xpath="//button[@class='ta-item list-group-item ng-star-inserted'] [2]")
	WebElement selectcountry;
	
	@FindBy(css=".action__submit")
	WebElement submit;
	
	By results= By.cssSelector(".ta-results");
	
	public void SelectCountry(String Countryname)
	{
		Actions a= new Actions(driver);
		a.sendKeys(selectcountry, Countryname).build().perform();
		waitforelementappear(results);
		selectcountry.click();
	}
		
	public ConfirmationPage submitorder()
	{
		submit.click();
		return new ConfirmationPage(driver);
	}


}
