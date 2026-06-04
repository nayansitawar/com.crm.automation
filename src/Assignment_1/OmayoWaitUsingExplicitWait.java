package Assignment_1;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OmayoWaitUsingExplicitWait {
	public static void main(String[] args) {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(15));
		Actions act= new Actions(driver);
		WebElement dropButton = driver.findElement(By.className("dropbtn"));
		act.moveToElement(dropButton).perform();
		dropButton.click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Facebook']")));
		WebElement facebook = driver.findElement(By.xpath("//a[text()='Facebook']"));
		act.keyDown(Keys.CONTROL).click(facebook).perform();
		driver.navigate().refresh();
		wait.until(ExpectedConditions.elementToBeClickable(By.id("timerButton")));
		driver.findElement(By.id("timerButton")).click();
		Alert alert = driver.switchTo().alert();
		alert.accept();
		driver.quit();
	}
}
