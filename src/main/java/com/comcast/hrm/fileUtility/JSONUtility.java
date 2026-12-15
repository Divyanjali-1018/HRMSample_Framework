package com.comcast.hrm.fileUtility;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class JSONUtility {
	
	public Object getDataFromJSON(String key) throws IOException, ParseException {
		FileReader FileR=new FileReader("./src/main/resources/config.json");
		JSONParser parser=new JSONParser();
		Object obj=parser.parse(FileR);
		JSONObject map=(JSONObject) obj;
		Object value=map.get(key);
		return value;
	}
}
