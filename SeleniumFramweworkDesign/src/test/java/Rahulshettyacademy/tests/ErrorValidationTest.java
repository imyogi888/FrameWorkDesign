package Rahulshettyacademy.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Rahulshettyacademy.TestComponent.BaseTest;
import Rahulshettyacademy.pageobjects.CartPage;
import Rahulshettyacademy.pageobjects.CheckoutPage;
import Rahulshettyacademy.pageobjects.ConfirmationPage;
import Rahulshettyacademy.pageobjects.ProductCatalogue;

public class ErrorValidationTest extends BaseTest {
	
	@Test
	public void LoginErrorValidation() throws IOException
	{
		String productname= "ZARA COAT 3";
		ProductCatalogue productCatalogue= landingpage.loginapplication("yogeshmishra007@gmail.com","Yogesh123");
		Assert.assertEquals("Incorrect email or password", landingpage.geterrormessage());
		
		
		
	}
	
	@Test
	public void ProductErrorValidation() throws IOException
	{
		String productname= "ZARA COAT 3";
		ProductCatalogue productCatalogue= landingpage.loginapplication("yogeshmishra0007@gmail.com","Yogesh@123");
		List<WebElement>products= productCatalogue.getproductlist();
		productCatalogue.addproductToCart(productname);
		CartPage cartpage= productCatalogue.goToCartPage();
		Boolean match= cartpage.verifyproductdisplay("Azracord233");
		Assert.assertFalse(match);
	
		
	}
}
