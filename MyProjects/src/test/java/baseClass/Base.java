package baseClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base {

	public static WebDriver driver;
	
	public static void launchBrowser() {

		WebDriverManager.chromedriver().setup();
		
		driver=new ChromeDriver();
		
		driver.manage().window().maximize();
	
	}
	public static void getUrl(String url) {

		driver.get(url);
	}
	public static void userName(WebElement user,String userName) {

		user.sendKeys(userName);
		
	}
	public static void password(WebElement pass,String userPassword) {
		
		pass.sendKeys(userPassword);
	
	}
	public static void loginButton(WebElement button) {
	
		button.click();
		
	}
	
	
}
