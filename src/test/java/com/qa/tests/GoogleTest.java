package com.qa.tests;



import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import org.testng.Assert;
import com.qa.pages.LoginPage;
import com.qa.base.BaseTest;

public class GoogleTest extends BaseTest {

    @BeforeMethod
    public void setup() throws InterruptedException {
        initialize();
        driver.get("https://opensource-demo.orangehrmlive.com/");
        Thread.sleep(3000);
    }

    @Test
    public void validLoginTest() throws InterruptedException {
        LoginPage login = new LoginPage(driver);
        login.login("Admin", "admin123");
        Thread.sleep(3000);
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("dashboard"));
    }

    @Test
    public void invalidLoginTest() throws InterruptedException {
        LoginPage login = new LoginPage(driver);
        login.login("Admin", "wrongpass");
        Thread.sleep(3000);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}



