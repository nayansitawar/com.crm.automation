package JavaScriptCodes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClickOnDisableElement {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.oracle.com/in/java/technologies/downloads/");
		Thread.sleep(2000);
		WebElement jdk = driver.findElement(By.linkText("jdk-17.0.19_linux-x64_bin.rpm"));
		driver.executeScript("arguments[0].scrollIntoView(true);", jdk);
		jdk.click();
		WebElement disbleElement = driver.findElement(By.linkText("Download jdk-17.0.19_linux-x64_bin.rpm"));
		driver.executeScript("arguments[0].click();", disbleElement);
	}
}
