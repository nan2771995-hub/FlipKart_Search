package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigManager{
    private static Properties properties;
    static{
        loadProperties();
    }
    private ConfigManager(){}

    private static void loadProperties(){
        String env = System.getProperty("env", "qa");
        String fileName = "config/"+env+".properties";
        try(InputStream inputStream = ConfigManager.class.getClassLoader().getResourceAsStream(fileName)){
            if (inputStream==null){
                throw new RuntimeException("config file not found "+fileName);
            }
            properties = new Properties();
            properties.load(inputStream);
        }
        catch(IOException e){
            throw new RuntimeException("failed to load config file",e);
        }
    }
    public static String get(String key){
        return properties.getProperty(key);
    }
}