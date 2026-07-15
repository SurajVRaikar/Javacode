package com.javacode;

public class Program6 {

	public static void main(String[] args) {

		StudentInfo student = new StudentInfo(
				"Suraj",
				"123456789012",
				"Bangalore",
				9876543210L,
				101,
				"BGS College of Engineering");

		System.out.println(student);
	}
}

// Parent Class
class CitizenInfo {

	private String name;
	private String aadharNo;
	private String address;
	private long phno;

	public CitizenInfo(String name, String aadharNo, String address, long phno) {
		this.name = name;
		this.aadharNo = aadharNo;
		this.address = address;
		this.phno = phno;
	}

	public String getName() {
		return name;
	}

	public String getAadharNo() {
		return aadharNo;
	}

	public String getAddress() {
		return address;
	}

	public long getPhno() {
		return phno;
	}
}

// Child Class
class StudentInfo extends CitizenInfo {

	private int rollNo;
	private String collegeName;

	public StudentInfo(String name, String aadharNo, String address, long phno,
			int rollNo, String collegeName) {

		super(name, aadharNo, address, phno);

		this.rollNo = rollNo;
		this.collegeName = collegeName;
	}

	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	public String getCollegeName() {
		return collegeName;
	}

	public void setCollegeName(String collegeName) {
		this.collegeName = collegeName;
	}

	@Override
	public String toString() {
		return "--------- Student Details ---------\n"
				+ "Name         : " + getName()
				+ "\nAadhar No   : " + getAadharNo()
				+ "\nAddress     : " + getAddress()
				+ "\nPhone No    : " + getPhno()
				+ "\nRoll No     : " + rollNo
				+ "\nCollege Name: " + collegeName;
	}
}