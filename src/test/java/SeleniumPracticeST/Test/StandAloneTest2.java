package SeleniumPracticeST.Test;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import SeleniumPracticeST.pageObjects.LandingPage;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class StandAloneTest2 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		
		LandingPage landingPage = new LandingPage(driver);
		
		driver.findElement(By.id("userEmail")).sendKeys("test01@test01.com");
		driver.findElement(By.cssSelector("div [placeholder='enter your passsword']")).sendKeys("Test@test01.com");
		driver.findElement(By.cssSelector("div [type ='submit']")).click();
		System.out.println(driver.findElement(By.id("toast-container")).getText());
		//System.out.println(driver.findElement(By.xpath("//div[@id='toast-container']/div")).getText());
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("toast-container")));

		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));

		for (int i = 0; i < products.size(); i++) {

			if (products.get(i).findElement(By.cssSelector("b")).getText().equals("ZARA COAT 3")) {

				products.get(i).findElement(By.cssSelector("button[class*='w-10']")).click();
				break;
			}
		}

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
		System.out.println(driver.findElement(By.xpath("//div[@id='toast-container']/div")).getText());
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("toast-container")));
		driver.findElement(By.cssSelector("li [routerlink*='cart']")).click();
		List<WebElement> cartItems = driver.findElements(By.cssSelector(".cartWrap h3"));
		for (int i = 0; i < cartItems.size(); i++) {

			if (cartItems.get(i).getText().equals("ZARA COAT 3")) {

				System.out.println("Product found in card");
				break;
			}
		}

		driver.findElement(By.xpath("//li/button[@type='button']")).click();
		Actions a = new Actions(driver);
		
		a.sendKeys(driver.findElement(By.cssSelector("div [placeholder='Select Country']")),"ind").build().perform();	
		//driver.findElement(By.cssSelector("div [placeholder='Select Country']")).sendKeys("IND");
		List<WebElement> countries = driver.findElements(By.cssSelector(".ta-results button"));

		for (int i = 0; i < countries.size(); i++) {

			if (countries.get(i).getText().contentEquals("India")) {

				countries.get(i).click();
				break;
			}
		}
		
		driver.findElement(By.cssSelector(".action__submit")).click();

	}

}
