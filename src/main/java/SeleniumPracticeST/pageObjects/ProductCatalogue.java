package SeleniumPracticeST.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumPracticeST.AbstractComponents.AbstractClass;

public class ProductCatalogue extends AbstractClass {

	WebDriver driver;

	public ProductCatalogue(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}


	@FindBy(css = ".mb-3")
	List<WebElement> products;
	
	@FindBy(css = ".mb-3")
	WebElement productsMatch;
	
	@FindBy(css = ".ng-animating")
	WebElement spinner;
	

	By getProductNames = By.cssSelector("b");
	By addToCart = By.cssSelector("button[class*='w-10']");

	public List<WebElement> getProductList() {
		waitForElementToAppear(productsMatch);
		toasterToDisappear();
		return products;
	}

	public void getProductAndAddToCart(String productName) throws InterruptedException {

		for (int i = 0; i < getProductList().size(); i++) {

			if (products.get(i).findElement(getProductNames).getText().equals(productName)) {

				products.get(i).findElement(addToCart).click();
				break;
			}
		}
		toasterToAppear();
		getToasterText();
		Thread.sleep(1);
		//waitForElementToDisAppear(spinner);

	}

}
