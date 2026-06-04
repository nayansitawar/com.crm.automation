package DropDownMenu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class VerifyDropDownMenu {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/nayan/Downloads/demo%20(2).html");
		Thread.sleep(2000);
		
		WebElement singleSelect = driver.findElement(By.id("standard_cars"));
		
		Select sel= new Select(singleSelect);
		sel.selectByVisibleText("Toyota");
		if (sel.isMultiple()) {
			sel.deselectByVisibleText("Toyota");
			System.out.println("deselect is performed");
		}
		else {
			System.out.println("deselect is not perforrmed...");
			System.out.println("because dropdown menu is a single select");
		}
		Thread.sleep(2000);
		driver.close();
	}
}
