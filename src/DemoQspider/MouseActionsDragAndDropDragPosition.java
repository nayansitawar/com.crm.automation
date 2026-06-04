package DemoQspider;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseActionsDragAndDropDragPosition {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dragDrop/dragToCorrect?sublist=2");
	    Thread.sleep(2000);
		WebElement mobileCharger = driver.findElement(By.xpath("//div[text()='Mobile Charger']"));
		WebElement mobileCover = driver.findElement(By.xpath("//div[text()='Mobile Cover']"));
		WebElement laptopCharger = driver.findElement(By.xpath("//div[text()='Laptop Charger']"));
		WebElement laptopCover = driver.findElement(By.xpath("//div[text()='Laptop Cover']"));
		
		WebElement mobileAccessories = driver.findElement(By.xpath("//div[text()='Mobile Accessories']"));
		WebElement laptopAccessories = driver.findElement(By.xpath("//div[text()='Laptop Accessories']"));
		
		Actions act= new Actions(driver);
		act.dragAndDrop(mobileCharger, mobileAccessories).dragAndDrop(mobileCover, mobileAccessories).perform();
		act.dragAndDrop(laptopCharger, laptopAccessories).perform();
		act.dragAndDrop(laptopCover, laptopAccessories).perform();
		Thread.sleep(10000);
		driver.close();
	}
}
