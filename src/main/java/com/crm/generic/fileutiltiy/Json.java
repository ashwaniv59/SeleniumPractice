package com.crm.generic.fileutiltiy;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class Json {
	/**
	 * @author Ashwani Verma
	 * @param key
	 * This method is used to fetch the data from JSON file.
	 * @return
	 * @throws Throwable
	 * @throws IOException
	 * @throws ParseException
	 */
	public String getDataFromJsonFile(String key) throws Throwable, IOException, ParseException {
		JSONParser parser = new JSONParser();
		Object obj=parser.parse(new FileReader(""));
		JSONObject map=(JSONObject)obj;
		return map.get(key).toString();
	}
	

}
