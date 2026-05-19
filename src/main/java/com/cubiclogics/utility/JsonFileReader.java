package com.cubiclogics.utility;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

import com.cubiclogics.properties.ConfigProp;

import io.restassured.path.json.JsonPath;

public class JsonFileReader {

	public static Map<String, String> getJsonData(String setName) {

		String jsonFilePath = ConfigProp.InputDataJsonFile.getKey();

		String jsonContent;
		try {
			jsonContent = new String(java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(jsonFilePath)));
		} catch (Exception e) {
			throw new RuntimeException("Failed to read JSON file: " + jsonFilePath, e);
		}

		JsonPath jp = new JsonPath(jsonContent);

		Map<String, Object> rawMap = jp.getMap(setName);

		Map<String, String> resultMap = new HashMap<>();
		rawMap.forEach((k, v) -> resultMap.put(k, String.valueOf(v)));

		return resultMap;
	}

	public List<String> getArray(String key) {

		String jsonFilePath = ConfigProp.InputDataJsonFile.getKey();

		JsonPath jsonPath = new JsonPath(new File(jsonFilePath)); // ✅ CORRECT

		return jsonPath.getList(key);

	}

}
