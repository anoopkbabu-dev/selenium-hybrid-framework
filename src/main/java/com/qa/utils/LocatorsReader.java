package com.qa.utils;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
public class LocatorsReader {

    private Properties properties;

    public LocatorsReader() 
    {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream("src/main/resources/locators.properties")) 
        {
            properties.load(fis);
        } 
        catch (IOException e) 
        {
            throw new RuntimeException("Failed to load locators.properties file: " + e.getMessage());
        }
    }

    public String getProperty(String key) 
    {
        String value = properties.getProperty(key);

        if (value == null) 
        {
            throw new RuntimeException("Locator key '" + key + "' not found in locators.properties. Please check your property file.");
        }

        return value;
    }
}
