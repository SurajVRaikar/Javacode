package com.javacode;

public class Program13 {

	public static void main(String[] args) {

		FinalMethodDemo obj = new FinalMethodDemo();

		obj.show();
		obj.display();
	}
}

// Parent Class
class FinalMethodBase {

	final int a = 50;

	FinalMethodBase() {
		System.out.println("This is a default constructor");
	}

	final void show() {
		System.out.println("Value of final variable: " + a);
	}
}

// Child Class
class FinalMethodDemo extends FinalMethodBase {

	void display() {
		System.out.println("I am from subclass.");
	}

	// The following method is NOT allowed because show() is final.
	/*
	final void show() {
		System.out.println("I am from subclass");
	}
	*/
}