package MouseAndKeyboard;

import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SendValueWithoutWebElement {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		Actions act= new Actions(driver);
		act.keyDown(Keys.TAB).keyDown(Keys.TAB).keyDown(Keys.TAB).keyDown(Keys.TAB)
		.keyDown(Keys.TAB).keyDown(Keys.TAB).sendKeys("computer").keyDown(Keys.TAB)
		.keyDown(Keys.ENTER).perform();
	}
}
