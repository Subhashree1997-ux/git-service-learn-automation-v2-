package com.sample;

import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class Emp2 extends BaseClass {
	@Test
	public void amazon() {
		     getDriver();
		     //Hard assert
			//assertTrue(false);
			enterApplnUrl("https://www.amazon.in/");
	}

}
