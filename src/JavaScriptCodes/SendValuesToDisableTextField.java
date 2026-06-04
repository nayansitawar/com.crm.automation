package JavaScriptCodes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendValuesToDisableTextField {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(12));
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		Thread.sleep(2000);
		JavascriptExecutor js= (JavascriptExecutor) driver;
		WebElement disabledTextField = driver.findElement(By.id("datepicker1"));
		js.executeScript("arguments[0].value='04/05/2026'", disabledTextField);
	}
}	
