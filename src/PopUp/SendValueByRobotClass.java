package PopUp;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendValueByRobotClass {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		driver.findElement(By.id("small-searchterms")).click();
		Robot bot= new Robot();
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_N);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_A);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_Y);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_A);
		Thread.sleep(1000);
		bot.keyPress(KeyEvent.VK_N);
	
		bot.keyRelease(KeyEvent.VK_N);
		bot.keyRelease(KeyEvent.VK_A);
		bot.keyRelease(KeyEvent.VK_Y);
		bot.keyRelease(KeyEvent.VK_A);
		bot.keyRelease(KeyEvent.VK_N);
	}
}
