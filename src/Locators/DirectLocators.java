package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DirectLocators {
	public static void main(String[] args) throws InterruptedException {
		//open the browser
		ChromeDriver driver= new ChromeDriver();
		
		//maximize the browser
		driver.manage().window().maximize();
		
		//go to dws webpage
		driver.get("https://demowebshop.tricentis.com/");
	//	driver.navigate().to("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		//find element
		
		//finding the element by using tagname
	//	WebElement searchfield = driver.findElement(By.tagName("input"));
		
		//perform action on element
//		searchfield.sendKeys("faaaaaaaaaaaaaahhhhhhhhhhhh");
//		Thread.sleep(2000);
		
		//find the element by using classname
//		WebElement register = driver.findElement(By.className("ico-register"));
//		register.click();
		//close the browser
		
//		WebElement searchButton=driver.findElement(By.className("button-1"));
//		searchButton.click();
		
		
		
		
		//name locator
//		driver.findElement(By.name("q")).sendKeys("faaaaaaahhhhhhhh");
		//id locator
//		driver.findElement(By.id("small-searchterms")).sendKeys("faaaaaaaaaaaaaahhhhhhhhhhhhhhh");
//		driver.close();
		
		//linkText locator
//		driver.findElement(By.linkText("Register")).click();
	
		//partialLinkText locator
		driver.findElement(By.partialLinkText("Shopping")).click();
	
	}
}


/* name locator- 
 * 		it is used to locate the element based on the name attribute of a webelement
 * syntax - 
 * 		driver.findElement(By.name("AV"));
 * drawback of name locator- 
 * 		1. chances are there to find the multiple element
 * 		2. it will work only for the name attribute
 * 
 * 
 * id locator - 
 * 		it is used to locate the element based on id attribute of the webelement
 * syntax - 
 * 		driver.findElement(By.id("AV"))
 * drawback of id locator- 
 * 		1. if webpage id value as a dynamic then we are not preferring id locator
 * 
 * 
 * linkText locator - 
 * 		It is used to locate the element based on the exact text of the webelement 
 * syntax - 
 * 		driver.findElement(By.linkText("exact text");
 * drawback of linkText locator-
 * 		1. chances of finding multiple element will be there
 * 		2. linktext locator work only for the anchor tag(<a)
 *
 * 
 * partialLinkText locator -
 * 		it is used to locate the element based on the partial text of a webelement
 * syntax-
 * 		driver.findElement(By.partialLinkText("partial text");
 * drawback of partialLinkText locator-
 * 		1. it will find multiple element more than the linkText
 * 		2. it will work only for anchor tag (<a)
 * 
 * 
 * (locator name)    (HTML DOM)
 * tagname         - tag,
 * classname       - attribute,
 * name            - attribute,
 * id              - attribute,
 * linkText        - text,
 * partialLinkText - text,
 * 
 * 
 * assignment
 * 	write a script for register module in demowebshop applicatin
 * 		1.open the browser
 * 		2.maximize the browser
 * 		3.enter into dws homepade
 * 		4.after entering click on the register link
 * 		5.after clicking fill all the details of register form
 * 		6.close the browser
 * 
 * write a script for login module in dws application
 * 		1.open the browser
 * 		2.maximize the browser
 * 		3.enter into dws homepade
 * 		4.click on login link 
 * 		5.perform login
 * 		6.close the browser
 */
 
