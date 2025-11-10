package com.demoblaze.hybrid;

import org.testng.annotations.Test;

public class LoginTest extends Hooks {
@Test
public void verifyLogIn() throws Throwable  {
	driver.get("https://demoblaze.com/index.html");
	LoginPage login=new LoginPage(driver);
	login.openloginPopup();
	login.enterCredentials("9Admin9", "admin123");
	login.clickLoginBtn();
	Thread.sleep(3000);
	
}
}
