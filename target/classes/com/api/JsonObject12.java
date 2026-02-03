package com.api;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class JsonObject12 {
	public static void main(String[] args) throws IOException, ParseException {
		FileReader fr=new FileReader("C:\\Users\\subha\\eclipse-workspace\\SampleProject\\src\\test\\resources\\testdata.json");
		
		JSONParser jp=new JSONParser();
		Object parse = jp.parse(fr);
		
		JSONObject jo=(JSONObject)parse;
		Object object = jo.get("name");
		System.out.println(object);
		Object object2 = jo.get("age");
		Object object3 = jo.get("student");
		Object object4 = jo.get("grades");
		System.out.println(object2);
		System.out.println(object3);
		System.out.println(object4);
		
		Object object5 = jo.get("hobbies");
		JSONArray arr=(JSONArray)object5;
		System.out.println(arr);
		for(int i=0;i<arr.size();i++) {
			System.out.println(arr.get(i));
		}
		
		
		
	}
	

}
