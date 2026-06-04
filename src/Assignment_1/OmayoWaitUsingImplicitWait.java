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

public class OmayoWaitUsingImplicitWait {
	public static void main(String[] args) {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Actions act= new Actions(driver);
		WebElement dropButton = driver.findElement(By.className("dropbtn"));
		act.moveToElement(dropButton).perform();
		dropButton.click();
		WebElement facebook = driver.findElement(By.xpath("//a[text()='Facebook']"));
		facebook.sendKeys(Keys.CONTROL, Keys.ENTER);
		driver.navigate().refresh();
		wait.until(ExpectedConditions.elementToBeClickable(By.id("timerButton")));
		driver.findElement(By.id("timerButton")).click();
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.accept();
		driver.quit();
	}
}
