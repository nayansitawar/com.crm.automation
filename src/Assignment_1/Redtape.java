package Assignment_1;

import org.openqa.selenium.chrome.ChromeDriver;

public class Redtape {
	public static void main(String[] args) {
		
		// open the browser
		ChromeDriver driver= new ChromeDriver();
		
		// maximize the browser
		driver.manage().window().maximize();
		
		// enter into redtape page
		driver.get("https://redtape.com/");
		
		// close the webpage
		driver.close();
		
	}
}
