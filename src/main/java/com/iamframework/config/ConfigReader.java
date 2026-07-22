package com.iamframework.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties = new Properties();

    static {

    try (var inputStream = ConfigReader.class
            .getClassLoader()
            .getResourceAsStream("config.properties")) {

        if (inputStream == null) {
            throw new RuntimeException("config.properties file not found");
        }

        properties.load(inputStream);

    } catch (IOException e) {
        e.printStackTrace();
    }
}
    public static String getProperty(String key){
        return properties.getProperty(key);
    }
    

}
