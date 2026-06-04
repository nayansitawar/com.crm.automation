package DemoQspider;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActionsDragAndDropDragDefault {
	public static void main(String[] args) throws Exception {
		ChromeDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dragDrop?sublist=0");
		Thread.sleep(2000);
		
		Actions act=new Actions(driver);
		
		WebElement source= driver.findElement(By.xpath("//div[contains(text(),'Drag Me')]"));
		act.dragAndDropBy(source, 460, 168).perform();
		
		Thread.sleep(10000);
		driver.close();
	}
}
