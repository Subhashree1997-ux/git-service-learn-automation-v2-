package org.api;

public class Toppings {
	
	private String id;
	
	private String type;
	

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public Toppings(String id, String type) {
		super();
		this.id = id;
		this.type = type;
	}
	
	

}
