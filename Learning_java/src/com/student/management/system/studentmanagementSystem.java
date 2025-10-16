package com.student.management.system;

import java.util.Scanner;

public class studentmanagementSystem {

	public static void main(String[] args) {

		// Store the information of student

		String[] studentName = new String[100];
		int studentAge = 17;
		double marksObtainedinEnglish = 77.5;
		double marksObtainedinScience = 80;
		double marksObtainedinMaths = 75;
		String studentGrade = "A";
		int StudentRollNumber = 22;

		System.out.println("Student Management System");

		// REading values from the terminal or console!
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter the Student name");
		//studentName = scanner.next();
		System.out.println("Enter the Student age");
		studentAge = scanner.nextInt();
		System.out.println("Enter Student Rollno");
		StudentRollNumber = scanner.nextInt();
		
		System.out.println("Enter marks for English");
		marksObtainedinEnglish = scanner.nextDouble();
		
		System.out.println("Enter marks for Maths");
		marksObtainedinMaths = scanner.nextDouble();
		
		System.out.println("Enter marks for Science");
		marksObtainedinScience = scanner.nextDouble();
		
		
		double totalMArksObtained = marksObtainedinEnglish+marksObtainedinMaths+marksObtainedinScience;
		double percentageObtained = totalMArksObtained/3.0;
		
		if(percentageObtained>=95) {
			studentGrade = "A+";
		}
		else if (percentageObtained>=90)
		{
			studentGrade = "A";
			
		}
		else if (percentageObtained>=85)
		{
			studentGrade = "B+";
			
		}
		else if (percentageObtained>=80)
		{
			studentGrade = "B";
			
		}
		else if (percentageObtained>=75)
		{
			studentGrade = "C+";
			
		}
		else if (percentageObtained>=70)
		{
			studentGrade = "C";
			
		}
		else if (percentageObtained>=65)
		{
			studentGrade = "D+";
			
		}
		else if (percentageObtained>=60)
		{
			studentGrade = "D";
			
		}
		else if (percentageObtained>=55)
		{
			studentGrade = "E";
			
		}
		else if (percentageObtained>=50)
		{
			studentGrade = "F";
			
		}
		System.out.println("Enter student Grade");
		System.out.println("Enter the Student name"+studentName);
		System.out.println("Enter the Student Age"+studentAge);
		System.out.println("Enter the Student RollNo"+StudentRollNumber);
		System.out.println("Marks in English:" + marksObtainedinEnglish);
		System.out.println("Marks in Science:" + marksObtainedinScience);
		System.out.println("Marks in Maths:" + marksObtainedinMaths);
		System.out.println("Student Grade:" + studentGrade);

	}

}
