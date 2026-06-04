package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpath {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
//		xpath by attribute		
	//	WebElement gift25 = driver.findElement(By.xpath("//input[@value='Add to cart']"));
	//	gift25.click();

//		xpath by grup of index
	//	driver.findElement(By.xpath("(//input[@value='Add to cart'])[2]")).click();

//		xpath by text function
	//	WebElement text = driver.findElement(By.xpath("//strong[text()='Manufacturers']"));
	//	System.out.println(text.getText());
		/*
		 * if there is a problem with text function then go for contains which accept text funciton
		 */
		
//		xpath by contains function by text
	//	driver.findElement(By.xpath("(//a[contains(text(),'Digital downloads')])[1]")).click();
	
//		xpath by contains function by attribute	
		driver.findElement(By.xpath("//input[contains(@class,'search-box-text')]")).sendKeys("faaahahhahah"); 
	}
}
