package com.qa.utils;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
public class TestdataReader 
{

    private Properties properties;

    public TestdataReader() 
    {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream("src/main/resources/testdata.properties")) 
        {
            properties.load(fis);
        } 
        catch (IOException e) 
        {
            throw new RuntimeException("Failed to load testdata.properties file: " + e.getMessage());
        }
    }

    public String getProperty(String key) 
    {
        String value = properties.getProperty(key);
        if (value == null) 
        {
            throw new RuntimeException("Property '" + key + "' not found in testdata.properties");
        }
        return value;
    }
}
