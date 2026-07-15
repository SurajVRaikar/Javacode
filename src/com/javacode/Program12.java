package com.javacode;

public class Program12 {

	public static void main(String[] args) {

		FinalMethod obj = new FinalMethod();
		obj.show();
	}
}

class FinalMethod {

	// Final variable
	final int a = 50;

	// Constructor
	FinalMethod() {
		System.out.println("This is a default constructor");
	}

	// Final method
	final void show() {
		System.out.println("Value of final variable: " + a);
	}
}