package JavaScriptCodes;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollByElement {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		Thread.sleep(2000);
		WebElement drop = driver.findElement(By.className("dropbtn"));
		driver.executeScript("arguments[0].scrollIntoView(false);", drop);
	}
}
// if i provide true in scrollIntoView then the webelement would be at top
// if i provide false in scrollIntoView then the webelement would be at bottom