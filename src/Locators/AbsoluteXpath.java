package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class AbsoluteXpath {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		driver.findElement(By.xpath("/html/body/div[4]/div/div/div[2]/div/ul/li[1]/a")).click();
		Thread.sleep(1000);
		driver.close();
	}
}
/*xPath
 *  
 *  --> it is an xml path 
 *  -->	it is language we are using it to locate path of webElement
 *  	
 *  	xPath is classified into two types	
 *  	TYPES
 *  		1. Absolute xPath/static xPath
 *  		2. Relative xPath/dynamic xPath
 *  	1.Absolute xPath
 *		--> absolute xpath are nothing but static xpath to loacte the targeted element 
 *			we need to traverse from root of the html tree to the targeted WebElement   
 *  	-->	root is nothing but HTML tag
 *  	--> absolute xpath is represented by / symbol(froward slash)
 *  
 *  
 *  for child traversing xPath
 *  --> /tagName
 *  
 *  if there are multiple child with same tagName then we can specify element with the help of index
 *  here index strats form 1 , give index number of the tag ex: tagName[index]
 * 
 * 
 * 
 * assignment
 * write a script for searching product
 * 1. open the browser
 * 2. maximize the browser
 * 3. enter into dws page
 * 4. click on the login link
 * 5. perform login
 * 6. send some product name inside the searchfield
 * 7. search the product by pressing the search button
 * 8. perform logout
 * 9. close the browser`
 * --> condition --> use only absolute xpath locator
*/