package com.orangehrm.utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
	
	private static final Properties properties = new Properties();
	
	static {
		
		try(InputStream is = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties"))
		{
			if(is == null) {
				throw new RuntimeException("config.properties file not found");
			}
			properties.load(is);
		}
		
		catch(IOException e)
		{
			throw new RuntimeException("Failed to load config.properties", e);
		}
	}
	
	public static String getProperty(String key) {
		return properties.getProperty(key);
	}

}
