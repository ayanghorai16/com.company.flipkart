package com.company.flipkartDemo.utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigurationFile {
    public static String loadProperties(String Key) {
        String value = null;

        Properties prop = new Properties();
        FileInputStream input;

        try {
            input = new FileInputStream(System.getProperty("user.dir")+ "/Configuration/config.properties");
            prop.load(input);
            value = prop.getProperty(Key);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException er) {
            // TODO Auto-generated catch block
            er.printStackTrace();
        }

        return value;

    }

}
