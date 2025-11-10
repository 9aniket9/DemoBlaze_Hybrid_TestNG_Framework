package com.demoblaze.hybrid;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage extends BasePage {

	public CartPage(WebDriver driver) {
		super(driver);
	}
public By cart_page=By.xpath("//a[normalize-space()='Cart']");
public By place_order=By.xpath("//button[normalize-space()='Place Order']");
public By name_field=By.xpath("//input[@id='name']");
public By country_field=By.xpath("//input[@id='country']");
public By city_field=By.xpath("//input[@id='city']");
public By credit_card_field=By.xpath("//input[@id='card']");
public By month_field=By.xpath("//input[@id='month']");
public By year_field=By.xpath("//input[@id='year']");
public By purchase=By.xpath("//button[normalize-space()='Purchase']");
public By confirmation=By.xpath("//button[normalize-space()='OK']");

public void opencart() {
	click(cart_page);
}
public void placeOrder() {
	click(place_order);
}
public void enterDetails(String name,String country,String city,String credit,String month,String year) {
	type(name_field, name);
	type(country_field, country);
	type(city_field, city);
	type(credit_card_field, credit);
	type(month_field, month);
	type(year_field, year);
}
public void purchaseBtn() {
	click(purchase);
	click(confirmation);
}

}
