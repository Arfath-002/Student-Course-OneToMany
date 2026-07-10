package com.hibernate.config;

import com.hibernate.exception.InternalServiceException;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;

public class PropertiesConfig {private static final Properties properties = new Properties();
    private static final PropertiesConfig instance = new PropertiesConfig();

    private PropertiesConfig() {
        List<String> filesToLoad = Arrays.asList("message.propeerties");

        for (String filename : filesToLoad) {
            try(InputStream inputStream=getClass().getClassLoader().getResourceAsStream(filename)){
                if(inputStream!=null){
                    properties.load(inputStream);
                }else{
                    throw new InternalServiceException("failed to load"+filename);
                }

            }catch(IOException e){
                throw new InternalServiceException(e.getMessage());
            }

        }
    }
    public static PropertiesConfig getInstance(){
        return instance;
    }
    public  String getProperties(String key){
        return properties.getProperty(key);
    }
}
