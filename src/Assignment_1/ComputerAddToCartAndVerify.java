package Assignment_1;

import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class ComputerAddToCartAndVerify {
	public static void main(String[] args) throws Exception {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		
		driver.findElement(By.linkText("Simple Computer")).click();
		Thread.sleep(200);
		driver.findElement(By.id("product_attribute_75_5_31_96")).click();
		Thread.sleep(200);
		driver.findElement(By.id("product_attribute_75_6_32_99")).click();
		Thread.sleep(200);
		driver.findElement(By.id("product_attribute_75_3_33_103")).click();
		Thread.sleep(200);
		driver.findElement(By.id("product_attribute_75_8_35_108")).click();
		Thread.sleep(200);
		driver.findElement(By.id("addtocart_75_EnteredQuantity")).clear();
		Thread.sleep(200);
		driver.findElement(By.id("addtocart_75_EnteredQuantity")).sendKeys("5");
		Thread.sleep(200);
		driver.findElement(By.id("add-to-cart-button-75"));
		Thread.sleep(200);
		
		driver.findElement(By.id("topcartlink")).click();
		Thread.sleep(200);
		
		List<WebElement> pro = driver.findElements(By.linkText("Simple Computer"));
		if(pro.size()>0)
				System.out.println("simple computer added successfully ");
			else
			{
				TakesScreenshot ts= (TakesScreenshot) driver;
				File from=ts.getScreenshotAs(OutputType.FILE);
				File to = new File(".\\ScreenShot\\SimpleComputer.png");
				FileHandler.copy(from, to);
			}     
        Thread.sleep(4000);
		driver.close();             
		     

	}
}

