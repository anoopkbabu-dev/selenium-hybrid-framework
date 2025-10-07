package com.qa.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader 
{
    private Properties properties;

    public ConfigReader() 
    {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream("src/main/resources/config.properties")) 
        {
            properties.load(fis);
        } 
        catch (IOException e) 
        {
            throw new RuntimeException("Failed to load config.properties file: " + e.getMessage());
        }
    }

    public String getProperty(String key) 
    {
        String value = properties.getProperty(key);
        if (value == null) 
        {
            throw new RuntimeException("Property '" + key + "' not found in config.properties");
        }
        return value;
    }
}
