package com.javacode;

public class Program9 {

	public static void main(String[] args) {

		Car car = new Car();
		car.vehicleType();
	}
}

class Car {

	// Constructor
	public Car() {
		System.out.println("I'm from Car");
	}

	// Method
	public void vehicleType() {
		System.out.println("Vehicle Type: Car");
	}
}