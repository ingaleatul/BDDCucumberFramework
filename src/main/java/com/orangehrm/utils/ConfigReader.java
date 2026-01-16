package com.orangehrm.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties prop;

    public static void init_prop() {
        prop = new Properties();
        try {
            FileInputStream ip = new FileInputStream("config.properties");
            prop.load(ip);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {
        if (prop == null) {
            init_prop();
        }
        return prop.getProperty(key);
    }
}
