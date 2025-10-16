package com.student.management.system.oop;

public class Runner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			
		Person s1 = new Student("Uday", 17 ,"9765575277" ,"address1", 28, 80, 70, 71);
		Person s2 = new Student("Ajju", 16 ,"9765525277" ,"address1", 28, 80, 70, 71);
		((Student)s1).calculateTotalMarks();
		((Student)s1).calculatepercentage();
		((Student)s1).calculateGrade();
		((Student)s1).displaystudentinfo();
		
		
		s1.updateInformation("Pune");

		((Student)s1).displaystudentinfo();
		
		Person t1= new Teacher("Ajinkya", 28, "8989755432", "Pune", "T101", "JAVA", 10);
		((Teacher) t1 ).displayTeacherInformation();
		t1.updateInformation("Bangalore");
		((Teacher) t1 ).displayTeacherInformation();
		
		System.out.println("Total people joined today  "+Person.getTotalPersonCount());
		System.out.println("Total student joined today  "+Student.getStudentCount());
		
		System.out.println("Total Teacher joined today  "+Teacher.getTeacherCount());
		
		

		
	}

}
