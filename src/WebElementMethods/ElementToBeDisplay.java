package WebElementMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ElementToBeDisplay {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.myntra.com/");
		WebElement genz = driver.findElement(By.xpath("//a[@data-group='genz']"));
		Actions act= new Actions(driver);
		act.moveToElement(genz).perform();
		Thread.sleep(2000);
		WebElement tshirt = driver.findElement(By.xpath("//a[@data-reactid='874' and text()='T-shirts Under ₹299']"));
		System.out.println(tshirt.getAttribute("class"));
		System.out.println(tshirt.getAttribute("style"));
		System.out.println(tshirt.getAttribute("href"));
		if (tshirt.isDisplayed()) {
			System.out.println("test script is passed and web element is displayed");
		}
		else {
			driver.close();
			throw new Exception("test script is failed and webelement is not displayed");
		}
		driver.close();
	}
}
