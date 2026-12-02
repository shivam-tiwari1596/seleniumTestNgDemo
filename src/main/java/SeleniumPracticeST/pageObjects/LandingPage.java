package SeleniumPracticeST.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import SeleniumPracticeST.AbstractComponents.AbstractClass;

public class LandingPage extends AbstractClass {

	WebDriver driver;

	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(id = "userEmail")
	WebElement userEmail;

	@FindBy(css = "div [placeholder='enter your passsword']")
	WebElement userPass;

	@FindBy(css = "div [type ='submit']")
	WebElement loginBtn;
	
	@FindBy(xpath= "//div[@id='toast-container']/div")
	WebElement toasterText;
	
	@FindBy(css ="[class*='flyInOut']")
	WebElement errorMessage;

	public ProductCatalogue loginApplication(String email, String password) {

		userEmail.sendKeys(email);
		userPass.sendKeys(password);
		loginBtn.click();
		System.out.println(toasterText.getText());
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		return productCatalogue;

	}
	
	public String getErrorMessage() {
		waitForElementToAppear(errorMessage);
		return errorMessage.getText();
		
	}

	public void goTo() {

		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}

}
