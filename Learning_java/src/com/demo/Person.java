package com.demo;

public class Person {
	
	private String name;
	private int id;
	
	
	public Person(){
		System.out.println("DEfault constructor");
		
	}
	
	public Person(String name, int id) {
		this();
		this.name = name;
		this.id = id;
		System.out.println("Parameterized 1 constructor");
	}
     
	public Person(Person other)
	{
		System.out.println("Copy Constructor");
		this.name = other.name;
		this.id = other.id;
		
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	
	
	
	

}
