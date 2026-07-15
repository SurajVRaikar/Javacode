package com.javacode;

public class Program4 {

	private String name;
	private int income;
	private String gender;
	private int age;

	// Getter and Setter for Name
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	// Getter and Setter for Income
	public int getIncome() {
		return income;
	}

	public void setIncome(int income) {
		this.income = income;
	}

	// Getter and Setter for Gender
	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	// Getter and Setter for Age
	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public static void main(String[] args) {

		Program4 person = new Program4();

		person.setName("Suraj");
		person.setIncome(50000);
		person.setGender("Male");
		person.setAge(22);

		System.out.println("Name   : " + person.getName());
		System.out.println("Income : " + person.getIncome());
		System.out.println("Gender : " + person.getGender());
		System.out.println("Age    : " + person.getAge());
	}
}