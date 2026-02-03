package org.api;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;


public class ExecuteSerial {
	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {


		File f=new File("C:\\Users\\subha\\eclipse-workspace\\SampleProject\\src\\test\\resources\\sample3.json");

		ObjectMapper mapper=new ObjectMapper();

		address4 add=new address4("chennai","tamilnadu");

		ArrayList<String> al=new ArrayList();


		al.add("java");
		al.add("selenium");
		al.add("python");
		al.add("api");

		Serialization pojo=new Serialization("aji", 23, true, add, al);

		mapper.writeValue(f,pojo);



	}



}
