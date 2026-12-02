package SeleniumPracticeST.Test;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import SeleniumPracticeST.TestComponents.BaseTest;
import SeleniumPracticeST.pageObjects.CartPage;
import SeleniumPracticeST.pageObjects.CheckoutPage;
import SeleniumPracticeST.pageObjects.ConfirmationPage;
import SeleniumPracticeST.pageObjects.LandingPage;
import SeleniumPracticeST.pageObjects.OrdersPage;
import SeleniumPracticeST.pageObjects.ProductCatalogue;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class SubmitOrderTest extends BaseTest {

	@Test(groups = { "Regression", "Purchase" }, dataProvider = "getData")
	public void submitOrder(String email, String password, String productName) throws IOException, InterruptedException {
		//String productName = "ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication(email, password);
		productCatalogue.getProductList();
		productCatalogue.getProductAndAddToCart(productName);
		CartPage cartPage = productCatalogue.clickCartButton();
		Assert.assertTrue(cartPage.confirmProductsOnCartPage(productName),
				"Product 'ZARA COAT 3' was not found on the cart page.");
		CheckoutPage checkout = cartPage.clickCheckout();
		checkout.selectCountry("ind");
		ConfirmationPage confirmationPage = checkout.placeOrder();
		Assert.assertEquals(confirmationPage.orderConfirmationMsg().getText().trim(), "THANKYOU FOR THE ORDER.");

	}

	@Test(dependsOnMethods = { "submitOrder" }, groups = { "Smoke" })
	public void orderHistoryTest() {
		String productName = "ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication("test01@test01.com", "Test@test01.com");
		OrdersPage ordersPage = new OrdersPage(driver);
		// ProductCatalogue productCatalogue =
		// landingPage.loginApplication("test01@test01.com", "test@test01.com");
		// OrdersPage ordersPage=
		ordersPage.goToOrdersPage();
		ordersPage.veryfyOrderDisplayed(productName);

	}
	
	@DataProvider
	public Object[][] getData() {

		return new Object[][] { { "test01@test01.com", "Test@test01.com", "ZARA COAT 3" },
				{ "test02@test02.com", "Test@test01.com", "ADIDAS ORIGINAL" } };

	}

}
