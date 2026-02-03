package com.sample;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class Emp1 extends BaseClass{
	@Test
	public void facebook() {
	    getDriver();
	    //Hard assert
		//assertTrue(false);
		enterApplnUrl("https://www.facebook.com/");
		
	}

}
