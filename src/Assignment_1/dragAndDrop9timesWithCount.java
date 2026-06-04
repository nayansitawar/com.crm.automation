package Assignment_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class dragAndDrop9timesWithCount {
	public static void main(String[] args) throws Exception {
		  WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	       
	        driver.get("https://demo.automationtesting.in/Static.html");

	        Thread.sleep(2000);

	        Actions act = new Actions(driver);
	     
	        WebElement source1 = driver.findElement(By.id("angular"));
	        WebElement source2 = driver.findElement(By.id("mongo"));
	        WebElement source3 = driver.findElement(By.id("node"));

	        WebElement target = driver.findElement(By.id("droparea"));

	        int source1Cnt = 0;
	        int source2Cnt = 0;
	        int source3Cnt = 0;

	        for (int i = 1; i <= 9; i++) {

	            int random = (int)(Math.random()*3);

	            if (random == 0) {
	                act.dragAndDrop(source1, target).perform();
	                source1Cnt++;
	            }
	            else if (random == 1) {
	                act.dragAndDrop(source2, target).perform();
	                source2Cnt++;
	            }
	            else {
	                act.dragAndDrop(source3, target).perform();
	                source3Cnt++;
	             }

	            Thread.sleep(500);
	        }

	        System.out.println("Selenium  : " + source1Cnt);
	        System.out.println("Automation : " + source2Cnt);
	        System.out.println("Testing  : " + source3Cnt);

	        driver.close();
	}
}
