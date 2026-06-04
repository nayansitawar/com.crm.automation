package DropDownMenu;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AssignmentSelectAll {
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/nayan/Downloads/demo%20(2).html");
		Thread.sleep(2000);
		
//	 List<WebElement> multiSel = driver.findElements(By.xpath("//select[@id='multiple_cars']/option"));
//		Select sel= new Select(multiSel);
//		for (int i = 1; ; i++) {
//			try {
//				sel.selectByIndex(i);
//			} catch (Exception e) {
//			//	driver.close();
//				throw new Exception("doneeeeeeeeeeeeeeeeeeee");
//			}
//		}
		
//	 	for (WebElement webElement : multiSel) {
//			webElement.click();
//		}
//	 	
//	 	driver.close();
	 
		WebElement multiSelect = driver.findElement(By.id("multiple_cars"));
		Select sel= new Select(multiSelect);
		List<WebElement> options = sel.getOptions();
		int i=1;
		for (WebElement web : options) {
			sel.selectByIndex(i++);
			Thread.sleep(500);
		}
		
	}
}
/* write a script to read the text from the dropdown menu 
 * open the browser
 * maximize the browser
 * enter into demp page
 * after enterring read all the text of the drop down menu in single select dropdown menu
 * close the browser
 * 
 * 
 * write a script for dws demo site 
 * open the browser
 * maximize the browser
 * enter ino dws homepage
 * verify the homepage by using url
 * after verification , click on login button
 * efter clicking the login page verify by using title
 * close the browser
 * 
 * write a script for digital dropdown menu
 * open the browser
 * maximize the browser
 * enter directly into digital download page
 * verify the digital download page by using webelement
 * after verifying perform select all action in sort by dropdown menu
 * close the browser
 */