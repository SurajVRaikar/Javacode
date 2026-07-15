package com.javacode;

import java.util.Scanner;

public class Program5 {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);

		String name, city;
		int id;

		System.out.print("Enter Customer Id : ");
		id = s.nextInt();
		s.nextLine();

		System.out.print("Enter Customer Name : ");
		name = s.nextLine();

		System.out.print("Enter Customer City : ");
		city = s.nextLine();

		System.out.println();

		// Default Constructor
		Customer c1 = new Customer();
		c1.setCustomerId(id);
		c1.setName(name);
		c1.setCustomerCity(city);

		System.out.println("Customer Details (Default Constructor)");
		System.out.println(c1);

		System.out.println();

		// Parameterized Constructor
		Customer c2 = new Customer(name, id, city);

		System.out.println("Customer Details (Parameterized Constructor)");
		System.out.println(c2);

		s.close();
	}
}

class Customer {

	private String name;
	private int customerId;
	private String customerCity;

	// Default Constructor
	public Customer() {
	}

	// Parameterized Constructor
	public Customer(String name, int customerId, String customerCity) {
		this.name = name;
		this.customerId = customerId;
		this.customerCity = customerCity;
	}

	// Getters and Setters
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public String getCustomerCity() {
		return customerCity;
	}

	public void setCustomerCity(String customerCity) {
		this.customerCity = customerCity;
	}

	@Override
	public String toString() {
		return "Customer ID : " + customerId +
			   "\nCustomer Name : " + name +
			   "\nCustomer City : " + customerCity;
	}
}