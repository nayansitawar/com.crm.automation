package Assignment_1;

import org.openqa.selenium.chrome.ChromeDriver;

public class Zomato {
	public static void main(String[] args) {
		ChromeDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.zomato.com/");
		
		driver.close();
	}
}
