package com.qa.base;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {

    public WebDriver driver;

    public void initialize() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
}