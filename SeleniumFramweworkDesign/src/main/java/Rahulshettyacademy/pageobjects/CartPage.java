package Rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Rahulshettyacademy.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {
	
	WebDriver driver;
	
	public CartPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	

	
	@FindBy(css=".subtotal button")
	WebElement checkoutele;
	
	@FindBy(css=".cartSection h3")
	List <WebElement> cardproducts;
	
	public Boolean verifyproductdisplay(String productname)
	{
		Boolean match= cardproducts.stream().anyMatch(cardproduct-> cardproduct.getText().equalsIgnoreCase(productname));
		return match;
	}
	
	public CheckoutPage goToCheckout()
	{
		checkoutele.click();
		return new CheckoutPage(driver);
	}
	
}
