package Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ActionOnMultipleElement {
	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		
		
		// 1st way	
		// locating by using common attribute
//		List<WebElement> poll = driver.findElements(By.name("pollanswers-1"));
	//	System.out.println(poll);
//		System.out.println(poll.getFirst());
//		for(WebElement web: poll) {
//			web.click();
//			Thread.sleep(2000);
//		}

		
		
		// 2nd way
		// locating by traversing from common parent
		List<WebElement> poll2 = driver.findElements(By.xpath("//ul[@class='poll-options']/li/input"));
		for(WebElement web: poll2) {
			web.click();
			Thread.sleep(2000);
		}
		driver.close();
	}
}
/*
*	independent and dependent xPath
*	1) find independent element
*	2) traverse to the dependent element
*	
*
*	Parent traversing 
*	syntax-> /..
*
*	sibling traversing
*	syntax-> upward   -> /preceding-sibling::TagName
*			 downward -> /following-sibling::TagName
*
*	why we have to go for dependent and independent xpath?
*		to handle text of an webelement we go for dependent and independent xpath
*			dynamic means text which can change in future
*
*	
*
*	* findElements :-
*		it is webDriber method which is used to find multiple elements
*	  
*	  characteristics :-
*		-> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> ->
*		-> it is used to find multiple element											 ->
*		-> if it is matching multiple elements then it will return all the elements		 ->
*		-> if no element is matching then it will return Emptylist([])					 ->
*		-> return type of findElements is list<WebElement>								 ->
*		-> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> -> ->
*
*	  ways to find multiple elements:-
*		1) by using common attribute
*		2) by using traversing from common parent to targeted elements
*
*
*
*	assignment -> write script for demoWebShop page
*					open thee browser -> maximize -> enter into dws page -> click register/login/shopingcart and 
*											wishlit link by using findElements -> close
*
* 			   -> write script for ecommerece links which is present in the footer section
* 				open browsee -> maximize -> enter into dws -> click on e-commerce link , like facebook,twitter,rss,youtube
* 						google+ by using findElements-> close the broser
*/