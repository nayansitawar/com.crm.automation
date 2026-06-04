package DemoQspider;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActionsMouseHoverRatings {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/mouseHover/rating?sublist=2");
		Thread.sleep(1000);

		Actions act = new Actions(driver);
		WebElement source = driver.findElement(By.xpath("//html/body/div/div/div[2]/div/section/main/section/article/aside/div/aside/div/section[2]/section/div/div/label[1]"));
		WebElement target = driver.findElement(By.xpath("//html/body/div/div/div[2]/div/section/main/section/article/aside/div/aside/div/section[2]/section/div/div/label[4]"));
		Thread.sleep(2000);
		
		act.dragAndDrop(source, target);
		Thread.sleep(2000);
		act.perform();
		
		Thread.sleep(10000);
		driver.quit();
	}
}
