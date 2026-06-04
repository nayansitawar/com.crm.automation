package MouseAndKeyboard;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SendValueByKeyboard {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		
		Actions act= new Actions(driver);
		WebElement searchField = driver.findElement(By.id("small-searchterms"));
		act.sendKeys(searchField, "computer");
		act.perform();
		Thread.sleep(1000);
		
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
	}
}
