package com.demo;

public class Runner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
			Person p1 = new Person("Ajinkya", 01);
//			p1.setId(10);
//			p1.setName("Jatin");
			
			
			Person copyperson = new Person(p1);
			System.out.println(copyperson.getName());
			System.out.println(copyperson.getId());
					
	}

}
