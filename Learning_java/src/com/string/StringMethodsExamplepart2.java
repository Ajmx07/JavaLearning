package com.string;

public class StringMethodsExamplepart2 {

	public static void main(String[] args) {
				
		
		String data = "Hello World";
		
		
		String output = data.substring(1, 5);
		System.out.println(""+output+"");
		
		String newdata = data.replace('l', 'L');
		System.out.println(newdata);
		
		System.out.println(data.charAt(4));
		int index = data.indexOf('o');
		System.out.println(index);
		System.out.println(data.indexOf('o'));
		System.out.println(data.lastIndexOf('o'));
	}
}


