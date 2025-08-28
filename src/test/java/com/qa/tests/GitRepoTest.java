package com.qa.tests;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.gherkin.model.Given;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.opencsv.exceptions.CsvValidationException;
import com.qa.api.models.Repo;
import com.qa.utils.CSVUtil;
import com.qa.utils.GsonUtils;
import com.qa.utils.RetryAnalyzer;

import co.qa.api.base.BaseTest;
import io.qameta.allure.Epic;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import netscape.javascript.JSObject;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class GitRepoTest extends BaseTest {

	String reponame = "restassured-sample-repo";
	String credCSV = System.getProperty("user.dir") + "/src/main/java/com/qa/utils/testRepoData.csv";
	String repoName;

	@DataProvider(name = "repodata")
	private Iterator<Object[]> RepoInput() throws CsvValidationException, IOException {
		return CSVUtil.readCSV(credCSV, true);
	}

	@Test(priority = 1, dataProvider = "repodata")
	@Epic("POST Create Repo")
	private void CreateRepo(String name, String description, String private_a, String autoinit) {
		boolean pri_a = false;
		boolean auto_a = false;
		if(private_a.equalsIgnoreCase("true")){
			pri_a = true;
		}
		if(autoinit.equalsIgnoreCase("true")){
			auto_a = true;
		}
		Repo repo = new Repo(name, description, pri_a, auto_a);
		
		Response rep = given()
				       .auth().oauth2(token)
				       .header("Content-Type", "application/json")
				       .body(GsonUtils.toJson(repo))
				       .when()
				       .post("/user/repos")
				       .then()
				       .log().all()
				       .statusCode(201)
				       .extract().response();
		
		Repo createdRepo = GsonUtils.fromJson(rep.asString(), Repo.class);
		assertEquals(createdRepo.getName_local(), repo.getName_local());
		
		JsonObject repAdded = JsonParser.parseString(rep.asString()).getAsJsonObject();
		repoName = repAdded.get("name").getAsString();
		String perinfo = "{\n" +
				"  \"id\": 101,\n" +
				"  \"name\": \"Chandra\",\n" +
				"  \"email\": \"chandra@example.com\",\n" +
				"  \"address\": {\n" +
				"    \"street\": \"123 Main Street\",\n" +
				"    \"city\": \"Hyderabad\",\n" +
				"    \"zipcode\": \"500001\"\n" +
				"  },\n" +
				"  \"skills\": [\n" +
				"    \"Java\",\n" +
				"    \"Selenium\",\n" +
				"    \"Rest Assured\",\n" +
				"    \"API Testing\"\n" +
				"  ],\n" +
				"  \"projects\": [\n" +
				"    {\n" +
				"      \"projectId\": \"P1\",\n" +
				"      \"title\": \"Automation Framework\",\n" +
				"      \"technologies\": [\"Java\", \"TestNG\", \"Maven\"]\n" +
				"    },\n" +
				"    {\n" +
				"      \"projectId\": \"P2\",\n" +
				"      \"title\": \"API Testing Suite\",\n" +
				"      \"technologies\": [\"Rest Assured\", \"JSON\", \"OAuth2\"]\n" +
				"    }\n" +
				"  ],\n" +
				"  \"active\": true\n" +
				"}";
		
		
	/*	JsonPath js = new JsonPath(perinfo);
		String email = js.get("email");
		System.out.println(email);
		int id = js.getInt("id");
		System.out.println(id);
		boolean active = js.getBoolean("active");
		System.out.println(active);
		
		String city= js.getString("address.city");
		System.out.println(city);
		
		List<Object> array1 = js.getList("skills");
		System.out.println(array1);
		
		int projectsCount = js.getInt("projects.size()");
		
		for(int i = 0; i < projectsCount; i++) {
			System.out.println("Project ID " + js.getString("projects[" + i + "].projectId"));
		}*/
		//String v1 = rep.jsonPath().getString()
		//rep.jsonPath().
		
		JsonObject jsObj = JsonParser.parseString(perinfo).getAsJsonObject();
		int id = jsObj.get("id").getAsInt();
		JsonArray jsonSkills = jsObj.getAsJsonArray("skills");
		for (JsonElement jsonElement : jsonSkills) {
			System.out.println(jsonElement.getAsString());
		}
		System.out.println(id);
		
	}
	
	@Test(priority = 2)
	public void PatchRepo() {
		
		Repo repUpdate = new Repo();
		repUpdate.setName_local("repo1add");
		//repoId
		Response putRep = given()
			                 .auth().oauth2(token)
			                 .header("Content-Type", "application/json")
			                 .body(GsonUtils.toJson(repUpdate))
		                 .when()
		                      .patch("/repos/chandu0609/" + repoName)
		                 .then()
		                      .statusCode(200)
		                      .log().body()
		                      .extract().response();
		
		JsonObject jsonUpdate = JsonParser.parseString(putRep.asString()).getAsJsonObject();
		String updateName = jsonUpdate.get("name").getAsString();
		assertEquals("repo1add", updateName);
		
	}
	
	@Test(priority = 3, timeOut = 15000)
	public void getGitRepo() {
		
		Response rep = given()
				      .auth().oauth2(token)
				      .header("Content-Type", "application/json")
				      .pathParam("repoName", repoName)
				       .when()
				      .get("/repos/chandu0609/{repoName}")
				      .then()
				      .log().all()
				      .statusCode(200)
				      .extract().response();
				      
		JsonObject output = JsonParser.parseString(rep.asPrettyString()).getAsJsonObject();
		System.out.println(output);
		
	}
	
	
	@Test(priority = 4)
	public void deleteGitRepo() {
		
		Response rep = given()
				      .auth().oauth2(token)
				      .header("Content-Type", "application/json")
				       .when()
				      .delete("/repos/chandu0609/repo1add")
				      .then()
				      .log().all()
				      .extract().response();
				      
		int repoDeleteStatus = rep.statusCode();
		System.out.println(repoDeleteStatus);
		
	}

}
