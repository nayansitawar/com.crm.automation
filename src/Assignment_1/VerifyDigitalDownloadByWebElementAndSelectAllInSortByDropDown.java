package Assignment_1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class VerifyDigitalDownloadByWebElementAndSelectAllInSortByDropDown {
	public static void main(String[] args) throws Exception {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/digital-downloads");
		Thread.sleep(2000);
		List<WebElement> album = driver.findElements(By.xpath("//a[text()='3rd Album']"));
		if (album.size()>0) {
			System.out.println("i am in digital download page");
			WebElement sortBy = driver.findElement(By.id("products-orderby"));
			Select sel= new Select(sortBy);
			List<WebElement> options = sel.getOptions();
			int i=0;
			for (WebElement web : options) {
				sortBy = driver.findElement(By.id("products-orderby"));
				sel= new Select(sortBy);
				sel.selectByIndex(i++);
				Thread.sleep(500);
			}
		}
		else {
			driver.close();
			throw new Exception("i am not in digital download page and testvase is failed");
		}
		driver.close();
		
		
		
//		
//		try {
//			driver.findElement(By.xpath("//a[text()='3rd Album']"));
//			System.out.println("in dws");
//			
//		} catch (Exception e) {
//			throw new Exception("webelement not verified");
//		}
//		WebElement selectAll = driver.findElement(By.xpath("//select[@id='products-orderby']/option"));
//		Select sel= new Select(selectAll);
//		for (int i = 1; ; i++) {
//			try {
//				sel.selectByIndex(i);
//				Thread.sleep(500);
//			} catch (Exception e) {
//				driver.close();
//				throw new Exception("doneeeeeeeeeeeeeeeeeeee");
//			}
//		}
	
	}
}
