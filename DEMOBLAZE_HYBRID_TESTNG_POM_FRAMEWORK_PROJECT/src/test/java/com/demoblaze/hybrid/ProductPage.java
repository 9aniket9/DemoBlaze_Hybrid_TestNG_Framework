package com.demoblaze.hybrid;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;





public class ProductPage  extends BasePage{

	public ProductPage(WebDriver driver) {
		super(driver);
		
		
	}
	public By Laptop_Category=(By.xpath("(//a[normalize-space()='Laptops'])[1]"));
	public By product_item=By.xpath("//a[normalize-space()='Sony vaio i5']");
	public By add_cart=By.xpath("//a[normalize-space()='Add to cart']");
	public By alert_button=By.xpath("//button[normalize-space()='OK']");
	
public void select_phone_category() {
	click(Laptop_Category);
	}
public void select_product_item() {
	click(product_item);
	
}
public void add_product_cart()  {
	click(add_cart);
	click(alert_button);
	
	
	
}}
 


