package com.demoblaze.hybrid;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage  {
public By LogInLink=By.xpath("(//a[normalize-space()='Log in'])[1]");
public By UsernameField=By.xpath("//input[@id='loginusername']");
public By PasswordField=By.xpath("//input[@id='loginpassword']");
public By LoginBtn=By.xpath("//button[normalize-space()='Log in']");
	public LoginPage(WebDriver driver) {
		super(driver);
		
	}
public void openloginPopup() {
	click(LogInLink);
}
        public void enterCredentials(String username ,String password) {
        	click(UsernameField);
        	type(UsernameField,username);
        	click(PasswordField);
        	type(PasswordField,password);
        }
        public void clickLoginBtn() {
        	click(LoginBtn);
        	System.out.println("Clicked LoginBtn Successfully");
        }
    }


