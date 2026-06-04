package DropDownMenu;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class UsingAllMethodsOfSelect {
	public static void main(String[] args) throws Exception {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/nayan/Downloads/demo%20(2).html");
		
		WebElement singleDropdown = driver.findElement(By.id("standard_cars"));
		Select sel1= new Select(singleDropdown);
		Thread.sleep(1000);
		
		sel1.selectByIndex(1);	// selecting by index value
		Thread.sleep(1000);
		
		sel1.selectByValue("bmw");  //selecting by providing value of value attribute
		Thread.sleep(1000);
		
		sel1.selectByVisibleText("Ford"); // selecting by providing text
		Thread.sleep(1000);
		
		boolean checkMultiple1 = sel1.isMultiple();
		// checking whether it is multiple select or not
		System.out.println("is it multiple : "+checkMultiple1);
		
		List<WebElement> allOptions = sel1.getOptions();
		for (WebElement options : allOptions) {
			System.out.println(options.getText());
		}
		
		WebElement selected = sel1.getFirstSelectedOption();
		System.out.println("First selected : "+selected.getText());
		
		WebElement multiDropdown = driver.findElement(By.id("multiple_cars"));
		Select sel2= new Select(multiDropdown);
		
		if (sel2.isMultiple()) {
			// selecting multiple values
			sel2.selectByIndex(1);
			Thread.sleep(500);
			sel2.selectByValue("for");
			Thread.sleep(500);
			sel2.selectByVisibleText("Jaguar");
			Thread.sleep(500);
			
			//getting all options
			System.out.println("---getting all selected options----");
			List<WebElement> getSelectedOptions = sel2.getAllSelectedOptions();
			for (WebElement webElement : getSelectedOptions) {
				System.out.println(webElement.getText());
			}
			System.out.println("------over------");
			
			WebElement wrapped = sel2.getWrappedElement();
			System.out.println("wrapped elements :"+wrapped.getTagName());
			
			List<WebElement> selectedOptions = sel2.getAllSelectedOptions();
			for (WebElement options : selectedOptions) {
				System.out.println(options.getText());
			}
			
			sel2.deselectByIndex(1); 
			Thread.sleep(500);
			sel2.deselectByValue("for"); 
			Thread.sleep(500);
			sel2.deselectByVisibleText("Jaguar"); 
			Thread.sleep(500);
			
			sel2.deselectAll();
		}
		
		driver.close();
	}
}
