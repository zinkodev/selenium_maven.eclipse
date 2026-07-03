package com.zinkodevops.selenium_maven.eclipse;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class NewTest {

	private WebDriver webDriver;
	String url = "https://selenium-testing-nu.vercel.app/";

	// ─────────────────────────────────────────────
	// EXISTING TESTS
	// ─────────────────────────────────────────────
	@Test
	public void checkId() {
		webDriver.navigate().to("https://devopsessentials.github.io");
		WebElement we = webDriver.findElement(By.id("content"));
		System.out.println("id we: " + we.getAttribute("role"));
		Assert.assertEquals(we.getAttribute("role"), "contentinfo");
	}

	@Test
	public void checkTitle() {
		webDriver.navigate().to("https://devopsessentials.github.io");
		Assert.assertEquals(webDriver.getTitle(), "Home");
		System.out.println("title: " + webDriver.getTitle());
		webDriver.findElement(By.className("link")).click();
		Assert.assertTrue(webDriver.getTitle().contains("Wikipedia"));
		System.out.println("new title: " + webDriver.getTitle());
	}

	// ─────────────────────────────────────────────
	// TASK 1 - Check webpage title
	// ─────────────────────────────────────────────
	@Test
	public void checkWebpageTitle() {
		webDriver.navigate().to(url);
		Assert.assertEquals(webDriver.getTitle(), "Selenium");
		System.out.println("Page title: " + webDriver.getTitle());
	}

	// ─────────────────────────────────────────────
	// TASK 2 - Check button text
	// ─────────────────────────────────────────────
	@Test
	public void checkButtonText() {
		webDriver.navigate().to(url);
		WebElement button = webDriver.findElement(By.id("intro-button"));
		String text = button.getText();
		System.out.println("Button text: " + text);
		Assert.assertEquals(text, "Click to go to new page with timer");
	}

	// ─────────────────────────────────────────────
	// TASK 3 - Check login container exists
	// ─────────────────────────────────────────────
	@Test
	public void checkLoginContainerClassExist() {
		webDriver.navigate().to(url);
		WebElement container = webDriver.findElement(By.className("login-container"));
		Assert.assertNotNull(container);
		System.out.println("Login container found: " + container.getTagName());
	}

	// ─────────────────────────────────────────────
	// TASK 4 - Click button and check navigation
	// ─────────────────────────────────────────────
	@Test
	public void checkNavigation() {
		webDriver.navigate().to(url);
		WebElement button = webDriver.findElement(By.id("intro-button"));
		button.click();
		String currentUrl = webDriver.getCurrentUrl();
		System.out.println("Navigated to: " + currentUrl);
		Assert.assertTrue(currentUrl.contains("new-page"));
	}

	// ─────────────────────────────────────────────
	// TASK 5 - Count form groups (should be 2)
	// ─────────────────────────────────────────────
	@Test
	public void checkFormGroupCount() {
		webDriver.navigate().to(url);
		List<WebElement> formGroups = webDriver.findElements(By.className("form-group"));
		System.out.println("Number of form groups: " + formGroups.size());
		Assert.assertEquals(formGroups.size(), 2);
	}

	// ─────────────────────────────────────────────
	// TASK 6 [MEDIUM] - Invalid login
	// ─────────────────────────────────────────────
	@Test
	public void checkInvalidLogin() {
		webDriver.navigate().to(url);
		// Corrected IDs based on your screenshot
		WebElement username = webDriver.findElement(By.id("username-field"));
		WebElement password = webDriver.findElement(By.id("password-field"));
		WebElement loginBtn = webDriver.findElement(By.id("login-button"));

		username.sendKeys("Test user");
		password.sendKeys("password");
		loginBtn.click();

		// Updated ID based on your screenshot
		WebElement alert = webDriver.findElement(By.id("alert-container"));
		String alertText = alert.getText();
		System.out.println("Alert text: " + alertText);
		Assert.assertTrue(alertText.contains("Invalid"));
	}

	// ─────────────────────────────────────────────
	// TASK 7 [MEDIUM] - Valid login
	// ─────────────────────────────────────────────
	@Test
	public void checkValidLogin() {
		webDriver.navigate().to(url);
		// Corrected IDs based on your screenshot
		WebElement username = webDriver.findElement(By.id("username-field"));
		WebElement password = webDriver.findElement(By.id("password-field"));
		WebElement loginBtn = webDriver.findElement(By.id("login-button"));

		username.sendKeys("admin");
		password.sendKeys("test@123");
		loginBtn.click();

		// Updated ID based on your screenshot
		WebElement alert = webDriver.findElement(By.id("alert-container"));
		String alertText = alert.getText();
		System.out.println("Alert text: " + alertText);
		Assert.assertTrue(alertText.contains("Correct"));
	}

	// ─────────────────────────────────────────────
	// TASK 8 - Progress bar exists by ID
	// ─────────────────────────────────────────────
	@Test
	public void checkProgressBarById() {
		webDriver.navigate().to(url + "new-page.html");
		WebElement progressBar = webDriver.findElement(By.id("progress-bar"));
		Assert.assertNotNull(progressBar);
		System.out.println("Progress bar found by ID");
	}

	// ─────────────────────────────────────────────
	// TASK 9 - Progress bar exists by CSS class
	// ─────────────────────────────────────────────
	@Test
	public void checkProgressBarByClass() {
		webDriver.navigate().to(url + "new-page.html");
		WebElement progressBar = webDriver.findElement(By.cssSelector(".progress-bar.bg-info"));
		Assert.assertNotNull(progressBar);
		System.out.println("Progress bar found by CSS class");
	}

	// ─────────────────────────────────────────────
	// TASK 10 - Progress bar initially empty
	// ─────────────────────────────────────────────
	@Test
	public void checkProgressBarInitiallyEmpty() {
		webDriver.navigate().to(url + "new-page.html");
		WebElement progressBar = webDriver.findElement(By.id("progress-bar"));
		String text = progressBar.getText();
		System.out.println("Initial progress text: '" + text + "'");
		Assert.assertTrue(text.isEmpty());
	}

	// ─────────────────────────────────────────────
	// TASK 11 - Wait 3 seconds, check 30%
	// ─────────────────────────────────────────────
	@Test
	public void checkProgressAfter3Seconds() throws InterruptedException {
		webDriver.navigate().to(url + "new-page.html");
		WebElement progressBar = webDriver.findElement(By.id("progress-bar"));
		Thread.sleep(3000);
		String text = progressBar.getText();
		System.out.println("Progress after 3s: " + text);
		Assert.assertEquals(text, "30%");
	}

	// ─────────────────────────────────────────────
	// TASK 12 - Check every second for 10 seconds
	// ─────────────────────────────────────────────
	@Test
	public void checkProgressEverySecond() throws InterruptedException {
		webDriver.navigate().to(url + "new-page.html");
		// Added a short delay so the timer has a chance to start before the first check
		Thread.sleep(800);
		WebElement progressBar = webDriver.findElement(By.id("progress-bar"));

		for (int i = 1; i <= 10; i++) {
			Thread.sleep(1000);
			String expected = (i * 10) + "%";
			String actual = progressBar.getText();
			System.out.println("Second " + i + " → Expected: " + expected + " | Actual: " + actual);
			Assert.assertEquals(actual, expected);
		}
	}

	// ─────────────────────────────────────────────
	// SETUP & TEARDOWN
	// ─────────────────────────────────────────────
	@BeforeTest
	public void beforeTest() {
		String chromeDriverDir = "C:\\Users\\itzin\\Desktop\\RP Agile Course\\chromedriver-win64\\chromedriver.exe";
		System.setProperty("webdriver.chrome.driver", chromeDriverDir);

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--remote-allow-origins=*");

		webDriver = new ChromeDriver(options);
	}

	@AfterTest
	public void afterTest() {
		webDriver.quit();
	}
}