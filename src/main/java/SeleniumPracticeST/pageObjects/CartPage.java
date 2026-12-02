package SeleniumPracticeST.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumPracticeST.AbstractComponents.AbstractClass;

public class CartPage extends AbstractClass {

	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}



	@FindBy(css = ".cartWrap h3")
	List<WebElement> cartItems;

	@FindBy(xpath = "//li/button[@type='button']")
	WebElement checkoutBtn;

	public List<WebElement> getProductsOnCartPage() {
		return cartItems;
	}

	public boolean confirmProductsOnCartPage(String productName) {
	    for (int i = 0; i < getProductsOnCartPage().size(); i++) {
	        if (getProductsOnCartPage().get(i).getText().equalsIgnoreCase(productName)) {
	            return true;
	        }
	    }
	    return false;
	}

	public CheckoutPage clickCheckout() {
		checkoutBtn.click();	
		CheckoutPage checkout = new CheckoutPage(driver);
		return checkout;
	}

}
