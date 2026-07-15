package com.javacode;

public class Program16 {

	public static void main(String[] args) {

		RegistrationStudent obj = new RegistrationStudent(101, "Leo", 12000, "JAVA");

		System.out.println(obj);

		if (obj instanceof Registerable)
			System.out.println("Student is registered for the course.");
		else
			System.out.println("Student is not registered for the course.");
	}
}

interface Registerable {
}

class RegistrationStudent implements Registerable {

	int id;
	String name;
	double fees;
	String course;

	public RegistrationStudent(int id, String name, double fees, String course) {
		this.id = id;
		this.name = name;
		this.fees = fees;
		this.course = course;
	}

	public String toString() {
		return "ID : " + id +
				"\nName : " + name +
				"\nFees : " + fees +
				"\nCourse : " + course;
	}
}