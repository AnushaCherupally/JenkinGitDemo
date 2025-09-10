

import java.time.Duration;

 
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Login {
	@Test
	public void login() {
		WebDriverManager.chromedriver().setup();		
		WebDriver driver = new ChromeDriver();
		
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://www.saucedemo.com/");
		
		WebElement name= driver.findElement(By.id("user-name"));
		name.sendKeys("Anu");
		
		WebElement pwd= driver.findElement(By.id("password"));
		pwd.sendKeys("xyz");
		
		driver.findElement(By.id("login-button")).submit();
		
		WebElement err=driver.findElement(By.tagName("h3"));
		System.out.println(err.getText());
		
		driver.close();
		
	}

}
