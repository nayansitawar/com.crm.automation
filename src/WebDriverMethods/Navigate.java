package WebDriverMethods;

import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate {
	public static void main(String[] args) throws InterruptedException {
		//open the browser
		ChromeDriver driver= new ChromeDriver();
		
		//maaximize the browser
		driver.manage().window().maximize();
		
		//open the dws page
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		//open new amazon page
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		
		//back to dws page
		driver.navigate().back();
		Thread.sleep(2000);
		
		//forward the page
		driver.navigate().forward();
		Thread.sleep(2000);
		
		//refresh the page
		driver.navigate().refresh();
		Thread.sleep(2000);
		
		//close the browser
		driver.close();
	}
}
