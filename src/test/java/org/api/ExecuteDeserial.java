package org.api;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ExecuteDeserial {

	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {

		FileReader fr=new FileReader("C:\\Users\\subha\\eclipse-workspace\\SampleProject\\src\\test\\resources\\sample3.json");

		DeserializePojo pojo=new DeserializePojo();

		ObjectMapper mapper=new ObjectMapper();

		DeserializePojo value = mapper.readValue(fr,pojo.getClass());

		String name = value.getName();

		System.out.println(name);

		int age = value.getAge();

		System.out.println(age);
       address5 address = value.getAddress();
		String city = address.getCity();
		System.out.println(city);
		String state = address.getState();
		System.out.println(state);

		ArrayList<String> courses = value.getCourses();
		for(String s:courses) {
			System.out.println(s);
		}






	}
}
