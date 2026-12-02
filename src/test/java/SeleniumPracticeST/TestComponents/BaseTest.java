package SeleniumPracticeST.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import SeleniumPracticeST.pageObjects.LandingPage;

public class BaseTest {

	public WebDriver driver;
	public LandingPage landingPage;

	public WebDriver initilizeDriver() throws IOException {

		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir")
				+ "\\src\\main\\java\\SeleniumPracticeST\\Resources\\GlobalData.properties");
		prop.load(fis);

		// Java ternary operator to check if the browser parameter is coming from
		// terminal or not, it not present is will use the default present in config
		// file
//		String browserName = System.getProperty("browser") != null ? System.getProperty("browser")
//				: prop.getProperty("browser");
//		// String browserName = prop.getProperty("browser");
//
//		if (browserName.contains("chrome")) {
//			ChromeOptions options = new ChromeOptions();
//			if (browserName.contains("headless")) {
//				options.addArguments("headless");
//			}
//			driver = new ChromeDriver(options);
//			driver.manage().window().setSize(new Dimension(1440,900));
//
//		} else if (browserName.equalsIgnoreCase("Firefox")) {
//
//			driver = new FirefoxDriver();
//
//		} else if (browserName.equalsIgnoreCase("Edge")) {
//
//			driver = new EdgeDriver();
//
//		}
//
//		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		return driver;
		String browserName = System.getProperty("browser") != null ? System.getProperty("browser")
				: prop.getProperty("browser");

		if (browserName.toLowerCase().contains("chrome")) {
			ChromeOptions options = new ChromeOptions();
			if (browserName.toLowerCase().contains("headless")) {
				options.addArguments("--headless=new");
			}
			driver = new ChromeDriver(options);
			driver.manage().window().setSize(new Dimension(1440, 900));// fullscreen

		} else if (browserName.equalsIgnoreCase("Firefox")) {
			driver = new FirefoxDriver();

		} else if (browserName.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
		}

		if (!browserName.toLowerCase().contains("headless")) {
			driver.manage().window().maximize();
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;

	}

	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {

		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File destination = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
		FileUtils.copyFile(source, destination);
		return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
	}

	@BeforeMethod(alwaysRun = true)
	public LandingPage launchApplication() throws IOException {

		driver = initilizeDriver();
		landingPage = new LandingPage(driver);
		landingPage.goTo();
		return landingPage;
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {

		driver.close();
	}

}
