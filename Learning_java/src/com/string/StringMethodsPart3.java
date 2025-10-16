package com.string;

import java.util.Arrays;

public class StringMethodsPart3 {

	public static void main(String[] args) {

		String data = "Hello World Hi How are you ?";

		String words[] = data.split(" ");

		for (String temp : words) {
			System.out.print(temp + " ");
		}

		System.out.println(" ");
		System.out.println(Arrays.toString(words));
	}

}
