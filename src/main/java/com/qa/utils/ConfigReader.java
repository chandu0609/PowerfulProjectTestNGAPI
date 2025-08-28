package com.qa.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	private static Properties prop;

	private ConfigReader() {
	}

	public static Properties ReadConfigFile() throws IOException {
		try {
			if (prop == null) {
				prop = new Properties();
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "/src/main/java/com/qa/utils/config.properties");
		prop.load(fis);
		return prop;
	}
}
