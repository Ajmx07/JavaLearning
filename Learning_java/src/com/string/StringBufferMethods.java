package com.string;

public class StringBufferMethods {

	public static void main(String[] args) {
		
		String str = "Hello World"; //String Intern pool
		
		String str1 = new String ("Hello World"); //Heap memory
		
		StringBuffer sb = new StringBuffer("Hello World"); //Mutable

		
//		System.out.println(str.length());
//		System.out.println(sb.length());
//		
//		System.out.println(str+"123");
//		System.out.println(str.concat("123"));
//		System.out.println(sb.append(123));
//		System.out.println(str.charAt(0));
//		System.out.println(sb.charAt(0));
//		
//		System.out.println(str.indexOf('e'));
//		System.out.println(str.indexOf("ello"));
//		System.out.println(sb.indexOf("e"));
		
		
//		System.out.println(str);
		System.out.println(sb);
//
//		System.out.println(str.lastIndexOf('e'));
//		System.out.println(sb.lastIndexOf("o"));
//		System.out.println(str.isEmpty());
//		System.out.println(sb.isEmpty());
		//reverse
		
//		System.out.println(sb.reverse());
		System.out.println(sb.insert(5, " java"));
//		System.out.println(sb.deleteCharAt(5));
//		System.out.println(sb.delete(0, 6));
		
		System.out.println(sb.replace(0, 5, "Hi"));
		
		//capacity
		StringBuffer sb2 = new StringBuffer();
		
		System.out.println(sb2.capacity());
		System.out.println(sb.length());
		System.out.println(sb.capacity());
		System.out.println(sb.append("This is a sample text i am adding"));
		System.out.println(sb.capacity());
	}
}
