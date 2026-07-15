package com.javacode;

public class Program10 {

	public static void main(String[] args) {

		Maruti800Demo obj = new Maruti800Demo();

		obj.vehicleType();
		obj.brand();
		obj.speed();
	}
}

// Parent Class
class CarDemo {

	public CarDemo() {
		System.out.println("I'm from Car");
	}

	public void vehicleType() {
		System.out.println("Vehicle Type : Car");
	}
}

// Child Class
class MarutiDemo extends CarDemo {

	public MarutiDemo() {
		System.out.println("Brand : Maruti");
	}

	public void brand() {
		System.out.println("Company : Maruti Suzuki");
	}
}

// Grandchild Class
class Maruti800Demo extends MarutiDemo {

	public Maruti800Demo() {
		System.out.println("Model : Maruti 800");
	}

	public void speed() {
		System.out.println("Maximum Speed : 80 Kmph");
	}
}