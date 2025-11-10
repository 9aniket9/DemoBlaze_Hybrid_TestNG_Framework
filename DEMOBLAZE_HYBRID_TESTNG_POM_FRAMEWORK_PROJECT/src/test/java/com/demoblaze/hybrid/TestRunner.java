package com.demoblaze.hybrid;


import org.testng.annotations.Test;

public class TestRunner extends Hooks{
	LoginTest logintest;
	ProductPage product;
	CartPage cart;
@Test(priority = 1)
public void logincredentials() throws Throwable {
	logintest=new LoginTest();
	logintest.verifyLogIn();
	
	
}
@Test(priority=2)
public void addproduct()    {
	try {
		product=new ProductPage(driver);
		product.select_phone_category();
		product.select_product_item();
		product.add_product_cart();
		
	} catch (Exception e) {
		System.out.println(e.getMessage());
	}
}@Test(priority = 3)
public void add_product_cart() {
	cart= new CartPage(driver);
	cart.opencart();
	cart.placeOrder();
	cart.enterDetails("abc", "ggg", "oiu", "nhhh", "hhh", "jjj");
	cart.purchaseBtn();



}}

