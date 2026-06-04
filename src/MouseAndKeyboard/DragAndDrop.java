package MouseAndKeyboard;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Static.html");
		Thread.sleep(2000);
		Actions act= new Actions(driver);
//		WebElement source1 = driver.findElement(By.id("node"));
//		WebElement source2 = driver.findElement(By.id("mongo"));
//		WebElement source3 = driver.findElement(By.id("angular"));
		WebElement target = driver.findElement(By.id("droparea"));
//		act.dragAndDrop(source1, target).dragAndDrop(source2, target).dragAndDrop(source3, target).perform();
		
	//	act.clickAndHold(source).release(target).perform();
		List<WebElement> source = driver.findElements(By.xpath("//div[@class='col-xs-2 col-xs-offset-1']/div/img"));
		for (WebElement web : source) 
		{
			act.dragAndDrop(web, target).perform();
		}
	
	}
}
