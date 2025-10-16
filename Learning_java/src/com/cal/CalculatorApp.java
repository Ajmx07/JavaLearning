package com.cal;

public class CalculatorApp {

	public static void main(String[] args) {
		// TODO Auto-generat

		double number1;
		int number3;
		int number2;
		number1 = 100;
		number2 = 5;
		double result;

		result = calculateSum(number1, number2);
		System.out.println(result);
		
		double x = calculateSubofTwoNumbers(number1, number2);
		System.out.println(x);

		double div = calculateMultiplicationofTwoNo(number1, number2);
		System.out.println(div);

		double mul = calculateMultiplicationofTwoNo(number1, number2);
		System.out.println(mul);

	}// end of main method

	private static double calculateMultiplicationofTwoNo(int number3, int number2) {
		double result;
		result = number3 * number2;
		return result;
	}

	private static double calculateMultiplicationofTwoNo(double number1, int number2) {
		double result;
		result = number1 / number2;
		return result;
	}

	public static double calculateSubofTwoNumbers(double number1, int number2) {
		double result;
		result = number1 - number2;
		return result;
	}

	public static double calculateSum(double number1, int number2)// Method Definition
	{

		double result = number1 + number2;
		return result;
	}

}
