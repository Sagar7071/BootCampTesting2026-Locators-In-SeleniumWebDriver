
//Test case 3: Negative password test
//Open page
//Type username student into Username field
//Type password incorrectPassword into Password field
//Push Submit button
//Verify error message is displayed
//Verify error message text is Your password is invalid!

package com.coforge.locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class NegativeTestDemo_02 {
                         
	WebDriver driver;
	
	String actualUrl= "https://practicetestautomation.com/practice-test-login/";
	
	@Test
	public void NegativeTestDemo() {
		
		driver = new ChromeDriver();
		driver.get(actualUrl);
		driver.manage().window().maximize();
		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.name("password")).sendKeys("Password123");
		driver.findElement(By.xpath("//button[@id='submit']")).click();
		
		String expectedUrl = driver.getCurrentUrl();
		driver.navigate().refresh();
		
		if(actualUrl.equals(expectedUrl)) {
			System.out.println("URL matched.....!..Your password is invalid!");
		} else {
			System.out.print("Logged in Successfully!!!");
		}
		
		driver.quit();
	}
}
