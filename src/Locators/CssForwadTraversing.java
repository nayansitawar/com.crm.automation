package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssForwadTraversing {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize(); 
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(1000);
		WebElement poll= driver.findElement(By.cssSelector(".block.block-poll>div>strong"));
		System.out.println(poll.getText());
		Thread.sleep(1000);
		driver.close();
	}
}
/* div[class='block block-poll']>div>strong
 * 					OR	
 * .block.block-poll>div>strong
 * 
 * traversing is done by using > symbol 
 *  "parent > child"
 *  
 *  if we are not getting the element which we want to , then use its parent which is unique and
 *  use that and traverse by use > symbol and use tagName here
 *  
 *  "(locateParent)parent>child tagName>child tagName(targated)"
 *  
 *  
 *  
 *  
 *  
 *  syntax for forward traversing in cssSelector
 * 	--> 	>tagName
 *  
 *  
 *  can we do forwad traversing in only cssSelector??
 *  
 *  xPath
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
 */
