package com.string;

public class StringDemo {

	public static void main(String[] args) {

		int x = 10;

		String name = "ajinkya";

		String name2 = "ajinkya";

		int y = 10;
		System.out.println(name.hashCode());
		System.out.println(name2.hashCode());
		System.out.println(name == name2);
		System.out.println(name.equals(name2));
		System.out.println(name.equalsIgnoreCase(name2));
		System.out.println(y == x);

	}

}
