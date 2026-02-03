package com.sample;


import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

public class TestCase extends BaseClass{
	
	@Before
	public void before() {
	System.out.println("before");
	}
	@BeforeClass
	public static void beforeClass() {
		System.out.println("before class");
		
	}
	@After
	public void after() {
		System.out.println("after");
	}
	@AfterClass
	public static void afterClass() {
		System.out.println("after class");
	
	}
	@Test
	public void forgotten() {
		System.out.println("forgotten");
		
	}
	@Test
	public void createAcc() {
		System.out.println("create acc");
	}
	

}
