package DropDownMenu;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReadTextFromDropDownMenu {
	public static void main(String[] args) throws Exception {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/nayan/Downloads/demo%20(2).html");
		Thread.sleep(2000);
		
		try {
			for (int i = 2; ; i++) {
				String text = driver.findElement(By.xpath("//select[@id='standard_cars']/option["+i+"]")).getText();
				System.out.println(text);
			}
		} catch (Exception e) {
			driver.close();
			throw new Exception("doneeeeeeeeeeeeeeeeeee");
		}
	}
}
