package com.wipro.techademy.day24;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FirstTest {

	@Test
	public void openGoogle() {
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.google.com");
	}
}
