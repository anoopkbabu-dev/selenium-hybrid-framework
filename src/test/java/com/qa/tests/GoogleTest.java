package com.qa.tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.qa.base.BaseTest;

public class GoogleTest extends BaseTest {

    @BeforeMethod
    public void setUpTest() {
        setUp();
    }

    @Test
    public void openGoogle() {
        driver.get("https://www.google.com");
        System.out.println("Title is: " + driver.getTitle());
    }

    @AfterMethod
    public void cleanUp() {
        tearDown();
    }
}
