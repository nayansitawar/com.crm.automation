package Basics;

import org.openqa.selenium.chrome.ChromeDriver;

public class StartUpScript {
	public static void main(String[] args) throws InterruptedException {
		// open the browser
		ChromeDriver driver= new ChromeDriver();
		
		// maximize the browser
		driver.manage().window().maximize();
		
		// enter into demowebshop page
		driver.get("https://demowebshop.tricentis.com/");
		// Thread.sleep(5000);
		
		// close the browser 
		driver.close();
	}
}
