package SeleniumPracticeST.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumPracticeST.AbstractComponents.AbstractClass;

public class OrdersPage extends AbstractClass {

	WebDriver driver;

	public OrdersPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(css = "table td:nth-child(3)")
	List<WebElement> ordersList;

	public boolean veryfyOrderDisplayed(String productName) {

		for (int i = 0; i < ordersList.size(); i++) {

			if (ordersList.get(i).getText().equalsIgnoreCase(productName)) {

				return true;
			}
		}
		return false;

	}

}
