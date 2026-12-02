package SeleniumPracticeST.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import SeleniumPracticeST.pageObjects.CartPage;
import SeleniumPracticeST.pageObjects.OrdersPage;

public class AbstractClass {

	WebDriver driver;


	
	
	public AbstractClass(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	//Notification with common locator on all the pages
		@FindBy(xpath= "//div[@id='toast-container']/div")
		WebElement toasterText;	
	
	public void toasterToAppear() {		
		waitForElementToAppear(toasterText);
	
	}

	public void toasterToDisappear() {	
		waitForElementToDisAppear(toasterText);
	
	}
	
	public void getToasterText() {	
		System.out.println(toasterText.getText());
	
	}
	
//Web elements reusable locators 

	public void waitForElementToAppear(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(ele));

	}

	public void waitForElementToDisAppear(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.invisibilityOf(ele));

	}
	
	public void waitForElementToDisAppear(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(findBy));

	}
	
//Common header section on all the pages
	
	
	
	@FindBy(css = "li [routerlink*='cart']")
	WebElement cartButton;
	
	@FindBy(css = "li [routerlink*='myorders']")
	WebElement ordersButtton;
	
	public CartPage clickCartButton() {
		cartButton.click();
		CartPage cartPage = new CartPage(driver);
		return cartPage;
	}
	
	public OrdersPage goToOrdersPage() {
		ordersButtton.click();
		OrdersPage ordersPage = new OrdersPage(driver);
		return ordersPage;
	}
	
	
}
