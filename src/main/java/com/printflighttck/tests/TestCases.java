package com.printflighttck.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType; 
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.printflighttkt.pom.HomePage;

public class TestCases {
	WebDriver driver;
	HomePage homePage; 

	@BeforeTest
	public void launchChromeBrowser() {
		driver = new ChromeDriver();
		homePage = new HomePage(driver); 
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
	}

	@Test(priority = 1)
	public void searchFlighttickets() throws InterruptedException {
		homePage.closePopUp();
		homePage.clickRoundTrip();
		homePage.enterSourceCity("Pune");
		homePage.enterDestinationCity("Hyderabad");
		homePage.selectDepartureDate();
		homePage.selectReturnDate();
		homePage.clickSearchButton();
		homePage.printCheapestFlightPrices();
		
		System.out.println("Flight search test complete.");
	}
	
	@Test(priority = 2)
	public void openGoogleInNewTab() throws InterruptedException {
		System.out.println("Starting new tab test...");
		
		String originalTab = driver.getWindowHandle();
		
		driver.switchTo().newWindow(WindowType.TAB);
		
		driver.get("https://www.google.com");
		System.out.println("On Google tab: " + driver.getTitle());
		
		Thread.sleep(2000);
		
		driver.close();
		driver.switchTo().window(originalTab);
		
		System.out.println("Back on MakeMyTrip tab: " + driver.getTitle());
	}
	

	@AfterTest
	public void closeBrowser() {
		driver.quit();
	}
}