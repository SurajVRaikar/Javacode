package com.javacode;

public class Program2 {

	public static void main(String[] args) {

		Student obj = new Student();

		obj.setName("Suraj");
		obj.setRollNo(101);

		System.out.println("Student Name : " + obj.getName());
		System.out.println("Roll Number  : " + obj.getRollNo());
	}
}

class Student {

	private String name;
	private int rollNo;

	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	public int getRollNo() {
		return rollNo;
	}
}