package Assignment_1;

import org.openqa.selenium.chrome.ChromeDriver;

public class Nike {
	public static void main(String[] args) {
		
		// open the browser
		ChromeDriver driver = new ChromeDriver();
		
		// maximize the browser
		driver.manage().window().maximize();
		
		// enter into nike page
		driver.get("https://www.nike.in/");
		
		// close the webpage
		driver.close();
	}
}
