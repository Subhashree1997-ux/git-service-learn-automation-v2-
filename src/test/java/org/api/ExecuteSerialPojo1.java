package org.api;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ExecuteSerialPojo1 {
public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
	File f=new File("C:\\Users\\subha\\eclipse-workspace\\SampleProject\\src\\test\\resources\\sample6.json");

	ObjectMapper mapper=new ObjectMapper();
	
	ArrayList<Toppings> li=new ArrayList<Toppings>();
	
	li.add(new Toppings("5001","None"));
	li.add(new Toppings("5002","Glazed"));
	li.add(new Toppings("5005","Sugar"));
	li.add(new Toppings("5006","Powdered Sugar"));
	li.add(new Toppings("5007","Chocolate with Sprinkles"));
	li.add(new Toppings("5003","Chocolate"));
	li.add(new Toppings("5004","Maple"));
	
	ArrayList<Batter> li2=new ArrayList<Batter>();
	
	li2.add(new Batter("1001","Regular"));
	li2.add(new Batter("1002","Chocolate"));
	li2.add(new Batter("1003","Blueberry"));
	li2.add(new Batter("1004","Devil Food"));
	
	Batters batter=new Batters(li2);
	
	
	SerializePojo1 s=new SerializePojo1("0001", "donut", "Cake", "0.55", batter, li);
	
	
	mapper.writeValue(f,s);
	
	
	
	
	
	
	
}
}
