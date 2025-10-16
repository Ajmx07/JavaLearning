package com.string;

public class StringMethodsExample {

	public static void main(String[] args) {

		String data = "Apple";
		String data2 = "    apple    ";
		System.out.println(data.hashCode());
		System.out.println(data2.hashCode());
// 		Method 1
//		System.out.println(data == data2);
//		System.out.println(data.equals(data2));
//		System.out.println(data.equalsIgnoreCase(data2));

//      Method 2: Length Check

		System.out.println(data.length());
		System.out.println(data2.length());

//		trim() Method

		data = data.trim();
		System.out.println(data);
		System.out.println(data.length());
		System.out.println(data.toLowerCase());
		System.out.println(data.toUpperCase());
		System.out.println(data + "124");
		System.out.println(data.concat("123"));
		System.out.println(data.charAt(4));
		System.out.println(data.contains("ppp"));
		System.out.println(data.isEmpty());
	}

}
