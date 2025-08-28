package co.qa.api.base;

import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.BeforeClass;

import com.qa.utils.ConfigReader;

import io.restassured.RestAssured;

public class BaseTest {
	Properties prop;
    protected String token;
    protected String username;
    
	@BeforeClass
	public void setUp() throws IOException {
		RestAssured.baseURI = "https://api.github.com";
		prop = ConfigReader.ReadConfigFile();
		token = getToken();
		username = getUserName();
	}

	private String getToken() {
		String token = System.getenv("Token_Secret");
		if (token == null || token.isEmpty()) {
			token = prop.getProperty("Token_Secret");
		}
		return token;
	}

	private String getUserName() {
		String username = System.getenv("Github-Username");
		if (username == null || username.isEmpty()) {
			username = prop.getProperty("Github-Username");
		}
		return username;
	}

}
