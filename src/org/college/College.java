package org.college;

public class College {
private void collegeName() {
System.out.println("college name is greens");
}private void collegeCode() {
System.out.println("colleg code i230");
}private void collegeRank() {
System.out.println("college rank is 10");
}public static void main(String[] args) {
	College c=new College();
	c.collegeName();
	c.collegeCode();
	c.collegeRank();
	Student s=new Student();
	s.studentName();
	s.studentDept();
	s.studentId();
	Hostel h=new Hostel();
	h.hostelName();
	Dept d=new Dept();
	d.deptName();
}
}
