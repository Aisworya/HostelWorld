package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
    static Properties prop;

    public static String get(String key) {
        try {
            if (prop == null) {
                prop = new Properties();
                FileInputStream fis = new FileInputStream(
                    "C:\\VsCode_Selenium\\selenium-demo\\src\\test\\java\\resources\\config.properties"
                );
                prop.load(fis);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return prop.getProperty(key);
    }
}

