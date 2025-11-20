package Rahulshettyacademy.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Rahulshettyacademy.TestComponent.BaseTest;
import Rahulshettyacademy.pageobjects.CartPage;
import Rahulshettyacademy.pageobjects.CheckoutPage;
import Rahulshettyacademy.pageobjects.ConfirmationPage;
import Rahulshettyacademy.pageobjects.LandingPage;
import Rahulshettyacademy.pageobjects.OrderPage;
import Rahulshettyacademy.pageobjects.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;

public class StandAloneTest extends BaseTest {
	String productname= "ZARA COAT 3";
	
	@Test(dataProvider="getData", groups= {"Purchase"})
	public void submitorder(HashMap<String,String>input) throws IOException 
	{
		
		ProductCatalogue productCatalogue= landingpage.loginapplication(input.get("email"), input.get("password"));
		List<WebElement>products= productCatalogue.getproductlist();
		productCatalogue.addproductToCart(input.get("product"));
		CartPage cartpage= productCatalogue.goToCartPage();
		Boolean match= cartpage.verifyproductdisplay(input.get("product"));
		Assert.assertTrue(match);
	
		CheckoutPage checkoutpage= cartpage.goToCheckout();
		checkoutpage.SelectCountry("india");
		ConfirmationPage confirmationpage= checkoutpage.submitorder();
		String confirmMessage=confirmationpage.getconfirmationmessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
	
		
	}

	@Test(dependsOnMethods= {"submitorder"})
	public void OrderHistoryTest()
	{
		
		ProductCatalogue productCatalogue= landingpage.loginapplication("yogeshmishra0007@gmail.com","Yogesh@123");
		OrderPage orderpage= productCatalogue.goToOrdersPage();
		Assert.assertTrue(orderpage.verifyOrderDisplay(productname));
	}	
	
//	public void getScreenshot(String testCaseName)
//	{
//		TakesScreenshot ts= (TakesScreenshot)driver;
//		File source= ts.getScreenshotAs(OutputType.FILE);
//		File file = new File(System.getProperty("user.dir")) + "//reports//"+ testCaseName + ".png");
//		FileUtils.copyFile(source, file);
//		return (System.getProperty("user.dir")) + "//reports//"+ testCaseName + ".png");
//	}
		
		@DataProvider
		public Object[][] getData()
		{
			HashMap<String,String> map= new HashMap<String,String>();
			map.put("email", "yogeshmishra0007@gmail.com");
			map.put("password",  "Yogesh@123");
			map.put("Product", "ZARA COAT 3");
			
			HashMap<String,String> map1= new HashMap<String,String>();
			map1.put("email", "Shetty@gmail.com");
			map1.put("password",  "Iamking@000");
			map1.put("Product", "ADIDAS ORIGINAL");
			
			
			return new Object[] [] {{map}, {map1} };
		}

	
}
