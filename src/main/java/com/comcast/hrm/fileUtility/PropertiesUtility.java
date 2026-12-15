package com.comcast.hrm.fileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtility {
	
	public String getDataFromPropFile(String key) throws IOException {
		
		FileInputStream fis=new FileInputStream("./src/main/resources/config.properties");
		Properties prop=new Properties();
		prop.load(fis);
		String value=prop.getProperty(key);
		return value;
	}
}
