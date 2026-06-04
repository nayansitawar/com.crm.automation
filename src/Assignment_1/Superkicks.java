package Assignment_1;

import org.openqa.selenium.chrome.ChromeDriver;

public class Superkicks {
	public static void main(String[] args) {
		
		// open the browser
		ChromeDriver driver = new ChromeDriver();
		
		// maximize the browser
		driver.manage().window().maximize();
		
		// enter into superkicks page
		driver.get("https://www.superkicks.in/");
		
		// close the webpage
		driver.close();
	}
}
