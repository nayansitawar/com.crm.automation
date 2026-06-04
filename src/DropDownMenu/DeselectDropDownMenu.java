package DropDownMenu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DeselectDropDownMenu {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/nayan/Downloads/demo%20(2).html");
		Thread.sleep(2000);
		
		WebElement multiSel = driver.findElement(By.id("multiple_cars"));
		Select sel= new Select(multiSel);
		sel.selectByVisibleText("Audi");
		Thread.sleep(2000);
		sel.selectByValue("bmw");
		Thread.sleep(2000);
		sel.selectByIndex(3);
		Thread.sleep(2000);
		
		
		
		sel.deselectByIndex(3);
		Thread.sleep(1000);
		sel.deselectByValue("bmw");
		Thread.sleep(1000);
		sel.deselectByVisibleText("Audi");
		Thread.sleep(1000);
		sel.selectByVisibleText("Audi");
		Thread.sleep(1000);
		sel.selectByValue("bmw");
		Thread.sleep(1000);
		sel.selectByIndex(3);
		Thread.sleep(1000);
		sel.deselectAll();
	}
}
