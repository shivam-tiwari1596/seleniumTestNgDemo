package SeleniumPracticeST.Test;

import org.testng.Assert;
import org.testng.annotations.Test;


import SeleniumPracticeST.TestComponents.BaseTest;
import SeleniumPracticeST.TestComponents.Retry;
import SeleniumPracticeST.pageObjects.CartPage;
import SeleniumPracticeST.pageObjects.CheckoutPage;
import SeleniumPracticeST.pageObjects.ConfirmationPage;
import SeleniumPracticeST.pageObjects.ProductCatalogue;

import java.io.IOException;


public class ErrorValidationTest extends BaseTest {

	@Test(groups ={"Smoke"})
	public void LoginErrorValidation() throws IOException, InterruptedException {

		landingPage.loginApplication("test01@test01.com", "1234");
		Assert.assertEquals(landingPage.getErrorMessage(),"Incorrect email or password.") ;
	}

	@Test(groups ={"Regression"})
	public void ProductErrorValidation() throws IOException, InterruptedException {

		String productName ="ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication("test01@test01.com", "Test@test01.com");
		productCatalogue.getProductList();
		productCatalogue.getProductAndAddToCart(productName);
		CartPage cartPage = productCatalogue.clickCartButton();
		Assert.assertFalse(cartPage.confirmProductsOnCartPage("ZARA COAT 33"),
				"Product 'ZARA COAT 3' was not found on the cart page.");
		CheckoutPage checkout = cartPage.clickCheckout();
		checkout.selectCountry("ind");
		ConfirmationPage confirmationPage = checkout.placeOrder();
		Assert.assertEquals(confirmationPage.orderConfirmationMsg().getText().trim(), "THANKYOU FOR THE ORDER.");

	}
}
