package com.student.management.system.oop;

public class Person {
	protected String name;
	protected int age;
	protected String contactnumber;
	protected String address;
	
	private static int personCounter=0;
	
	
	
	public Person(String name, int age, String contactnumber, String address) {
		super();
		if(validateAddress(address) && validateContactNumber(contactnumber)) {
		this.name = name;
		this.age = age;
		this.contactnumber = contactnumber;
		this.address = address;
		personCounter=personCounter+1;
		
	}}
	
	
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
		this.age = age;
	}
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
		if(validateAddress(address)) {
		this.address = address;
	}}
	
	private boolean validateAddress(String address)
	{
		if(address.isEmpty() || address==null)
		{
			System.err.println("invalid address");
			return false;
			
		}else
		{
			
			return true;
			}
	}
	
	
	private boolean validateContactNumber(String contactnumber)
	{
		if(contactnumber.matches("\\d{10}"))
		{
			return true;
		}else
		{
			System.err.println("Invalid contact number");
			return false;
		}
	}
	
	protected boolean updateInformation(String newAddress, String newContactNumber)
	{
		if (validateAddress(newAddress) && (validateContactNumber(newContactNumber))) {
			this.address = newAddress;
			this.contactnumber = newContactNumber;
			System.out.println("Updated contact number and adsress");
			return true;
		}else 
		{
			return false;
		}
		
	}
	protected boolean updateInformation(String newAddress)
	{
		if (validateAddress(newAddress)) {
			this.address = newAddress;
		
			System.out.println("Updated  adsress");
			return true;
		}else 
		{
			return false;
		}
		
	}
	
	protected boolean updateInformation(String newContactNumber, boolean update)
	{
		if (validateContactNumber(newContactNumber)) {
		
			this.contactnumber = newContactNumber;
			System.out.println("Updated contact numbers");
			return true;
		}else 
		{
			return false;
		}
		
	}
	
	
	public static int  getTotalPersonCount() {
		return personCounter;
	}
	
	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + ", contactnumber=" + contactnumber + ", address=" + address
				+ "]";
	}
	

}
