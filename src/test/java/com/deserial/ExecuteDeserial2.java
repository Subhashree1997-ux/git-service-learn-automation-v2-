package com.deserial;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;


import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ExecuteDeserial2 {
	
public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
	

	FileReader fr=new FileReader("C:\\Users\\subha\\eclipse-workspace\\SampleProject\\src\\test\\resources\\sample6.json");

	
	DeserializePojo1 pojo=new DeserializePojo1();

	ObjectMapper mapper=new ObjectMapper();

	DeserializePojo1 value = mapper.readValue(fr,pojo.getClass());

	String id = value.getId();
	System.out.println(id);
	
	String type = value.getType();
	System.out.println(type);
	
	String name = value.getName();
	System.out.println(name);
	
	String ppu = value.getPpu();
	System.out.println(ppu);
	
	Batters batters = value.getBatters();
	
	ArrayList<Batter> batter = batters.getBatter();
    
	for(Batter batter2:batter) {
		
		System.out.print(batter2.getId());
		System.out.print(batter2.getType());
		
	}
	
	ArrayList<Toppings> topping = value.getTopping();

	for(Toppings t:topping) {
		System.out.println(t.getId());
		System.out.println(t.getType());
	}
     
	
	
	 
	
	  
	  
}
}
