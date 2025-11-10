package com.demoblaze.hybrid;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Hooks {
public static WebDriver driver;
@BeforeClass
public  void setup() {
	WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	System.out.println("Browser launched Successfully");
}
@AfterClass
public void teardown() {
	if(driver!=null) {
		driver.quit();
		System.out.println("Browser Closed Successfully");
	}
}
}
