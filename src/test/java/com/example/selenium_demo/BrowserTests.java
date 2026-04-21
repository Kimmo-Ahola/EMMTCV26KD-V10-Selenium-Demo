package com.example.selenium_demo;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BrowserTests {
    WebDriver driver;

    @BeforeEach
    public void setup() {
        ChromeOptions options = new ChromeOptions();

        if ("true".equalsIgnoreCase(System.getenv("CI"))) {
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
        }

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://seleniumbase.io/demo_page");
    }

    @AfterEach
    public void teardown() {
        driver.quit();
    }

    @Test
    void testBrowser() {
        WebElement input = driver.findElement(By.id("myTextInput"));
        input.sendKeys("Hello");
        assertEquals("Hello", input.getAttribute("value"));
    }

    @Test
    void locatorById_HoverDropDownClickLink() throws InterruptedException {
        Thread.sleep(1000);
        WebElement dropDown = driver.findElement(By.id("myDropDown"));
        new Actions(driver).moveToElement(dropDown).perform();
        Thread.sleep(2000);

        WebElement link = driver.findElement(By.id("dropOption2"));
        new Actions(driver).moveToElement(link).perform();
        Thread.sleep(2000);

        link.click();
    }

    @Test
    void VerifyPurpleColorAfterButtonClick() {
        WebElement button = driver.findElement(By.id("myButton"));
        button.click();

        WebElement text = driver.findElement(By.id("pText"));
        String color = text.getCssValue("color");

        assertEquals("rgba(128, 0, 128, 1)", color);
    }

}
