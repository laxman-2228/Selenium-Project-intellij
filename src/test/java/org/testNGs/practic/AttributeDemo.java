package org.testNGs.practic;

import org.testng.annotations.Test;

public class AttributeDemo {

    @Test(priority = -2, description = "Login test Case", timeOut = 1)
    public void loginPage() throws InterruptedException {
        System.out.println("this is loginPage");
    }

    @Test(priority = -1, description = "HomePage Test Case", invocationCount = 3,invocationTimeOut = 2)
    public void homePage() {
        System.out.println("This is homepage");
    }

    @Test(priority = 0, description = "ProductPage Test Case")
    public void productPage() {
        System.out.println("This is productpage");
    }

    @Test(priority = 1, description = "Add TO CartPage Test Case")
    public void addToCartpage() {
        System.out.println("this is add to cartpage");
    }

    @Test(priority = 2, description = "Payment Page Test Case")
    public void paymentPage() {
        System.out.println("this is Payment page");
    }
}
