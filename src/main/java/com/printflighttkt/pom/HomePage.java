package com.printflighttkt.pom;

import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {
	WebDriver driver;
	WebDriverWait wait;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}

	// Locators
	By close = By.xpath("//span[@class='commonModal__close']");
	By roundTripButton = By.xpath("//li[@data-cy='roundTrip']");
	By sourceCity = By.id("fromCity");
	By sourceSearchBox = By.xpath("//input[@aria-controls='react-autowhatever-1']");
	By destinationCity = By.id("toCity");
	By destinationSearchBox = By.xpath("//input[@aria-controls='react-autowhatever-1']");
	By searchButton = By.xpath("//a[contains(@class, 'widgetSearchBtn')]");
	By flightPriceLocator = By.xpath("//div[@class='listingCard']//div[contains(@class, 'actual-price')]");
	
	// Action Methods
	public void closePopUp() {
		try {
			WebDriverWait popUpWait = new WebDriverWait(driver, Duration.ofSeconds(5));
			WebElement closeButton = popUpWait.until(ExpectedConditions.elementToBeClickable(close));
			closeButton.click();
		} catch (Exception e) {
			System.out.println("Pop-up not found or could not be closed. Continuing test...");
		}
	}

	public void clickRoundTrip() {
		WebElement roundTrip = wait.until(ExpectedConditions.elementToBeClickable(roundTripButton));
		roundTrip.click();
	}

	public void enterSourceCity(String fromCity) {
		WebElement sourceField = wait.until(ExpectedConditions.elementToBeClickable(sourceCity));
		sourceField.click();

		WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(sourceSearchBox));
		searchBox.sendKeys(fromCity);

		WebElement citySuggestion = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='" + fromCity + "']")));
		citySuggestion.click();
	}

	public void enterDestinationCity(String toCity) {
		WebElement destinationField = wait.until(ExpectedConditions.elementToBeClickable(destinationCity));
		destinationField.click();

		WebElement searchBox = wait.until(ExpectedConditions.elementToBeClickable(destinationSearchBox));
		searchBox.sendKeys(toCity);

		WebElement citySuggestion = wait
				.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='" + toCity + "']")));
		citySuggestion.click();
	}

	public void selectDepartureDate() {
		String dateXPath = "//div[@aria-label='Wed Dec 10 2025']";
		WebElement dateToClick = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(dateXPath)));

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", dateToClick);
		System.out.println("Departure date clicked.");
	}

	public void selectReturnDate() {
		String dateXPath = "//div[@aria-label='Mon Dec 22 2025']";
		WebElement dateToClick = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(dateXPath)));

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", dateToClick);
		System.out.println("Return date clicked.");
	}

	public void clickSearchButton() throws InterruptedException {
		WebElement searchBtn = wait.until(ExpectedConditions.presenceOfElementLocated(searchButton));

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", searchBtn);
		System.out.println("Search button clicked.");
		Thread.sleep(2000);
	}

	public void printCheapestFlightPrices() {
		try {
			// 1. Wait for flight listings to be visible
			wait.until(ExpectedConditions.visibilityOfElementLocated(flightPriceLocator));

			List<WebElement> priceElements = driver.findElements(flightPriceLocator);

			if (priceElements.isEmpty()) {
				System.out.println("No flight prices found. The search results page may not have loaded correctly.");
				return;
			}

			// 2. Extract, Clean, and Convert prices to a list of Integers
			List<Integer> prices = priceElements.stream().map(element -> {
				// Removes currency symbols, commas, and anything non-numeric
				String priceText = element.getText().replaceAll("[^0-9]", "").trim();
				try {
					return priceText.isEmpty() ? Integer.MAX_VALUE : Integer.parseInt(priceText);
				} catch (NumberFormatException e) {
					return Integer.MAX_VALUE;
				}
			}).filter(price -> price != Integer.MAX_VALUE).collect(Collectors.toList());

			// 3. Sort the prices
			Collections.sort(prices);

			// 4. Print the cheapest and second cheapest
			System.out.println("--- Flight Price Analysis ---");
			if (prices.size() >= 1) {
				System.out.println("Cheapest Flight Price: ₹" + prices.get(0));
			}
			if (prices.size() >= 2) {
				System.out.println("Second Cheapest Flight Price: ₹" + prices.get(1));
			} else {
				System.out.println("Only " + prices.size() + " unique price(s) found.");
			}
			System.out.println("-----------------------------");

		} catch (Exception e) {
			System.out.println("Error during price extraction: " + e.getMessage());
			System.out.println("This confirms the website's search results are not loading as expected.");
		}
	}
}