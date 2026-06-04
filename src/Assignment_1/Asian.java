package Assignment_1;

import org.openqa.selenium.chrome.ChromeDriver;

public class Asian {
	public static void main(String[] args) {
		
		// open the webpage
		ChromeDriver driver = new ChromeDriver();
		
		// maximize the webpage
		driver.manage().window().maximize();
		
		// open the aisan page
		driver.get("https://www.asianfootwears.com/");
		
		// close the webpage
		driver.close();
	}
}
