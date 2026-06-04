package DropDownMenu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelectDropDownMenu {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/nayan/Downloads/demo%20(2).html");
		Thread.sleep(2000);
		
		WebElement singleSelect = driver.findElement(By.id("standard_cars"));
		
		Select sel= new Select(singleSelect);
		
		//selecting by using text
		sel.selectByVisibleText("Ford");
		Thread.sleep(2000);
		
		//selecting by using value attribute
		sel.selectByValue("hda");
		Thread.sleep(2000);
		
		//selecting by using index position
		//here index starts from 0
		sel.selectByIndex(1);
		Thread.sleep(2000);
		sel.deselectAll();
		
		driver.close();
	}
}
