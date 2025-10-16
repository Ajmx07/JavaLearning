package com.student.management.system.oop;

import java.util.Objects;


public class Student extends Person {


	private int rollnumber;
	private double marksObtainedInEnglish;
	private double marksObtainedInMaths;
	private double marksObtainedInScience;
	private double totalMarks;
	private double percentage;
	private String grade;
	private static int studentCount=0;
	public double getTotalMarks() {
		return totalMarks;
	}

	public double getPercentage() {
		return percentage;
	}

	
	public Student(String name, int age, String contactnumber, String address,  int rollnumber,
			double marksObtainedInEnglish, double marksObtainedInMaths, double marksObtainedInScience) {

		super(name, age, contactnumber, address);

		if (validateAge(age) && validateRollNo(rollnumber) && validateMarks(marksObtainedInEnglish)
				&& validateMarks(marksObtainedInMaths) && validateMarks(marksObtainedInScience)
				&& validateAddress(address) && validateContactNumber(contactnumber)) {

		
			this.rollnumber = rollnumber;
			this.marksObtainedInEnglish = marksObtainedInEnglish;
			this.marksObtainedInMaths = marksObtainedInMaths;
			this.marksObtainedInScience = marksObtainedInScience;
			studentCount= studentCount+1;
		
		}
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name; // initialize the instance variable
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		if (age < 21 && age >= 10) {
			this.age = age;
		} else {
			System.out.println("Invalid age for student");
		}
	}

	public boolean validateAge(int age) {
		if (age < 21 && age >= 10) {
			return true;
		} else {
			System.err.println("Invalid age for student");
			return false;
		}

	}

	public boolean validateRollNo(int rollnumber) {
		if (rollnumber <= 100 && age >= 0) {
			return true;
		} else {
			System.err.println("Invalid rollno");
			return false;
		}

	}

	public boolean validateMarks(double marksforthesubject) {
		if (marksforthesubject >= 100 && marksforthesubject < 0) {
			System.err.println("Invalid marks");
			return false;
		} else {
			return true;
		}

	}

	public int getRollnumber() {
		return rollnumber;
	}

	public void setRollnumber(int rollnumber) {
		if (rollnumber >= 1) {
			this.rollnumber = rollnumber;
		} else {
			System.out.println("Invalid RollNo");
		}
	}

	public double getMarksObtainedInEnglish() {
		return marksObtainedInEnglish;
	}

	public void setMarksObtainedInEnglish(double marksObtainedInEnglish) {
		if (marksObtainedInEnglish >= 0 && marksObtainedInEnglish < 100) {
			this.marksObtainedInEnglish = marksObtainedInEnglish;
		} else {
			System.out.println("Invalid marks");
		}
	}

	public double getMarksObtainedInMaths() {
		return marksObtainedInMaths;
	}

	public void setMarksObtainedInMaths(double marksObtainedInMaths) {

		if (marksObtainedInMaths >= 0 && marksObtainedInMaths < 100) {
			this.marksObtainedInMaths = marksObtainedInMaths;
		} else {
			System.out.println("Invalid marks");
		}
	}

	public double getMarksObtainedInScience() {
		return marksObtainedInScience;
	}

	public void setMarksObtainedInScience(double marksObtainedInScience) {
		if (marksObtainedInMaths >= 0 && marksObtainedInMaths < 100) {

			this.marksObtainedInScience = marksObtainedInScience;
		} else {
			System.out.println("Invalid marks");
		}
	}

	public String getGrade() {
		return grade;
	}

	public void calculateTotalMarks() {

		totalMarks = marksObtainedInEnglish + marksObtainedInMaths + marksObtainedInScience;

	}

	public void calculatepercentage() {

		percentage = totalMarks / 3;
	}

	/**
	 * @return the address
	 */
	public String getAddress() {
		return address;
	}

	/**
	 * @param address the address to set
	 */
	public void setAddress(String address) {
		if (validateAddress(address)) {
			this.address = address;
		}
	}

	/**
	 * @return the contactno
	 */
	public String getContactno() {
		return contactnumber;
	}

	/**
	 * @param contactno the contactno to set
	 */
	public void setContactno(String contactno) {
		if (validateContactNumber(contactno)) {
			this.contactnumber = contactno;
		}
	}

	public boolean validateContactNumber(String contactNumber) {
		if (contactNumber != null && contactNumber.matches("\\d{10}")) {
			return true;
		} else {
			System.err.println("Invalid contact number");
			return false;
		}
	}

	
	
	
	public boolean validateAddress(String address) {
		if (!address.isEmpty()) {
			return true;
		} else {
			System.err.println("Address cannot be empty");
			return false;
		}
	}

	public void calculateGrade() {

		if (percentage == 0) {

			grade = "Cannot be Calculated";
		} else {

			if (percentage >= 95) {
				grade = "A+";
			} else if (percentage >= 90) {
				grade = "A";
			} else if (percentage >= 85) {
				grade = "B+";
			} else if (percentage >= 80) {
				grade = "B";
			} else if (percentage >= 70) {
				grade = "C+";
			} else if (percentage >= 65) {
				grade = "C";
			} else if (percentage >= 55) {
				grade = "D";
			} else if (percentage >= 45) {
				grade = "Fail";
			}

		}
	}

	@Override
	public int hashCode() {
		return Objects.hash(age, grade, marksObtainedInEnglish, marksObtainedInMaths, marksObtainedInScience, name,
				percentage, rollnumber, totalMarks);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return age == other.age && Objects.equals(grade, other.grade)
				&& Double.doubleToLongBits(marksObtainedInEnglish) == Double
						.doubleToLongBits(other.marksObtainedInEnglish)
				&& Double.doubleToLongBits(marksObtainedInMaths) == Double.doubleToLongBits(other.marksObtainedInMaths)
				&& Double.doubleToLongBits(marksObtainedInScience) == Double
						.doubleToLongBits(other.marksObtainedInScience)
				&& Objects.equals(name, other.name)
				&& Double.doubleToLongBits(percentage) == Double.doubleToLongBits(other.percentage)
				&& rollnumber == other.rollnumber
				&& Double.doubleToLongBits(totalMarks) == Double.doubleToLongBits(other.totalMarks);
	}

	public void displaystudentinfo() {

		System.out.println("-----------------Student information-------------");
		System.out.println("NAME:" + name);
		System.out.println("AGE:" + age);
		System.out.println("CONTACT NO:" + contactnumber);
		System.out.println("ADDRESS:" + address);
		System.out.println("ENGLISH MARKS:" + marksObtainedInEnglish);
		System.out.println("MATHS MARKS:" + marksObtainedInMaths);
		System.out.println("SCIENCE MARKS:" + marksObtainedInScience);
		System.out.println("----------------------------------------------");
		System.out.println("Total Makrs:" + totalMarks);
		System.out.println("PERCENTAGE:" + percentage + "%");
		System.out.println("GRADE:" + grade);
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", rollnumber=" + rollnumber + ", marksObtainedInEnglish="
				+ marksObtainedInEnglish + ", marksObtainedInMaths=" + marksObtainedInMaths
				+ ", marksObtainedInScience=" + marksObtainedInScience + ", totalMarks=" + totalMarks + ", percentage="
				+ percentage + ", grade=" + grade + ", address=" + address + ", contactno=" + contactnumber + "]";
	}
	
	
	
	public boolean updateInformation(String newAddress, String newContactNumber)
	{
		System.out.println("Requesting Parent Approval");
		boolean parentApprovalStatus=parentApproval();
		
		if (parentApprovalStatus)
		{
			if(super.updateInformation(newAddress, newContactNumber)) {
			System.err.println("Notifying the parent......");
			return true;
			}
		else {
			System.err.println("Not recieved  parent approval......");
			return false;
		}
		}
		return false;	
	}
	
	public boolean updateInformation(String newAddress)
	{
		System.out.println("Requesting Parent Approval");
		boolean parentApprovalStatus=parentApproval();
		
		if (parentApprovalStatus)
		{
			if(super.updateInformation(newAddress)) {
			System.err.println("Notifying the parent......");
			return true;
			}
		else {
			System.err.println("Not recieved  parent approval......");
			return false;
		}
		}
		return false;	
	}
	
	public boolean updateInformation(String newContactNumber, boolean update)
	{
		System.out.println("Requesting Parent Approval");
		boolean parentApprovalStatus=parentApproval();
		
		if (parentApprovalStatus)
		{
			if(super.updateInformation(newContactNumber, update)) {
			System.err.println("Notifying the parent......");
			return true;
			}
		else {
			System.err.println("Not recieved  parent approval......");
			return false;
		}
		}
		return false;	
	}
	
	
	private boolean parentApproval()
	{
		return true;
	}
	
	public static int getStudentCount()
	{
		return studentCount;
	}

}
