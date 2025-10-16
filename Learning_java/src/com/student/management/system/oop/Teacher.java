package com.student.management.system.oop;

import java.nio.channels.AsynchronousByteChannel;

public class Teacher  extends Person{


	
	private String empID;
	private String subject;
	private int yearsOfExperience;
	private double salary;
	private static int teachercount=0;
	
	private static final double BASE_SALARY=30000; //CONSTANTS -----final
	private static final double EXPERIENCE_BONUS = 2000;
	
	

	public Teacher(String name, int age, String contactnumber, String address, String empID, String subject, int yearsOfExperience) {
		super(name, age, contactnumber, address);
		
		if (validateAge(age) && validateContactNumber(contactnumber) && validateAddress(address) && validateEmpID(empID)
				&& validateSubject(subject) && validateYearsOfExperience(yearsOfExperience)) {
	
		this.empID = empID;
		this.subject = subject;
		this.yearsOfExperience = yearsOfExperience;
		calculateSalary();
		teachercount=teachercount+1;
	}}



	public boolean validateAddress(String address) {
		if (!address.isEmpty()) {
			return true;
		} else {
			System.err.println("Invalid Address");
		}
		return false;
	}

	public boolean validateSubject(String subject) {
		if (!subject.isEmpty()) {
			return true;
		} else {
			System.err.println("Invalid Subject");
		}
		return false;
	}

	public boolean validateEmpID(String empID) {
		if (empID.matches("T\\d{3}")) {
			return true;

		} else {
			System.err.println("Invalid Empid");
		}
		return false;
	}

	public boolean validateAge(int age) {
		if (age >= 21 && age <= 65) {
			return true;
		} else {
			System.err.println("Invalid Teacher Age");
			return false;
		}
	}

	public boolean validateYearsOfExperience(int yearsofExperience) {
		if (yearsofExperience >= 0 && yearsofExperience <= 35) {
			return true;
		} else {
			System.err.println("Invalid Teacher Experience");
			return false;
		}
	}

	public boolean validateContactNumber(String contactNumber) {
		if (contactNumber.matches("\\d{10}")) {
			return true;
		} else {
			System.err.println("Invalid Teacher Contact No");
			return false;

		}
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		if (validateAge(age)) {
		this.age = age;
	}}

	public String getContactnumber() {
		return contactnumber;
	}

	public void setContactnumber(String contactnumber) {
		if(validateContactNumber(contactnumber)) {
		this.contactnumber = contactnumber;
	}}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		if (validateAddress(address)) {
		this.address = address;
	}}

	public String getEmpID() {
		return empID;
	}

	public void setEmpID(String empID) {
		if (validateEmpID(empID)) {
		this.empID = empID;
	}}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		if(validateSubject(subject)) {
		this.subject = subject;
	}}

	public int getYearsOfExperience() {
		return yearsOfExperience;
	}

	public void setYearsOfExperience(int yearsOfExperience) {
		if (validateYearsOfExperience(yearsOfExperience)) {
		this.yearsOfExperience = yearsOfExperience;
	}}

	public double getSalary() {
		return salary;
	}
	
	

	private void calculateSalary()
	{
		salary = BASE_SALARY+(yearsOfExperience*EXPERIENCE_BONUS);
	}
	
	public void displayTeacherInformation() {
		System.out.println("-------------------------Teacher Info---------------------------");
		System.out.println("TEACHER NAME:" +name);
		System.out.println("EMP ID:" +empID);
		System.out.println("AGE:" +age);
		System.out.println("CONTACT NUMBER:" +contactnumber);
		System.out.println("ADDRESS " +address);
		System.out.println("Years of Experience " +yearsOfExperience);
		System.out.println("SALARY " +salary+"$");
		System.out.println("================================================================");
	}
	
	@Override
	public String toString() {
		return "Teacher [name=" + name + ", age=" + age + ", contactnumber=" + contactnumber + ", address=" + address
				+ ", empID=" + empID + ", subject=" + subject + ", yearsOfExperience=" + yearsOfExperience + ", salary="
				+ salary + "]";
	}
	
	public boolean updateInformation(String newAddress, String newContactNumber) {
	
	
		System.out.println("Notifyingg HR for Approval");
		
		boolean hrApproval = getHRApproval();
		
		
		if(hrApproval)
		{
			if(super.updateInformation(newAddress, newContactNumber))
			{
				System.out.println("Notifying teacher that information is updated");
				return true;
			}
		}
		return false;
	}
	
	
	public boolean updateInformation(String newAddress) {
		
		
		System.out.println("Notifyingg HR for Approval");
		
		boolean hrApproval = getHRApproval();
		
		
		if(hrApproval)
		{
			if(super.updateInformation(newAddress))
			{
				System.out.println("Notifying teacher that information is updated");
				return true;
			}
		}
		return false;
	}
	
	
	public boolean updateInformation(String newContactNumber, boolean update) {
		
		
		System.out.println("Notifyingg HR for Approval");
		
		boolean hrApproval = getHRApproval();
		
		
		if(hrApproval)
		{
			if(super.updateInformation(newContactNumber, update))
			{
				System.out.println("Notifying teacher that information is updated");
				return true;
			}
		}
		return false;
	}
	
	private boolean getHRApproval() {
		System.out.println("HR Approved the request");
		return true;
	}
	
	
	public static int getTeacherCount() {
		return teachercount;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
