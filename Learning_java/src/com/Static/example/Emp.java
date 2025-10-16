package com.Static.example;

public class Emp {
	
	
	
	private String name;
	public static String companyName;
	
	static {
		companyName = "Infosys";
		
		
	}

	public Emp(String name) {
		super();
		this.name = name;
		companyName = "Accenture";
	}

	
}
