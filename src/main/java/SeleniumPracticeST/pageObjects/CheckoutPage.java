package SeleniumPracticeST.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumPracticeST.AbstractComponents.AbstractClass;

public class CheckoutPage extends AbstractClass {

	WebDriver driver;

	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(css = "div [placeholder='Select Country']")
	WebElement searchCountry;

	// driver.findElements(By.cssSelector(".ta-results button")

	@FindBy(css = ".ta-results button")
	List<WebElement> countryResult;

	@FindBy(css = ".action__submit")
	WebElement placeOrder;

	public void selectCountry(String country) {

		Actions a = new Actions(driver);

		a.sendKeys(searchCountry, country).build().perform();

		for (int i = 0; i < countryResult.size(); i++) {

			if (countryResult.get(i).getText().contentEquals("India")) {

				countryResult.get(i).click();
				break;
			}
		}
	
	}
	
	public ConfirmationPage placeOrder() {
		placeOrder.click();
		return new ConfirmationPage(driver);
		
	}

}
