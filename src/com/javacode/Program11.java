package com.javacode;

public class Program11 {

	public static void main(String[] args) {

		FinalClassDemo obj = new FinalClassDemo();
		obj.show();
	}
}

final class FinalClassDemo {

	void show() {
		System.out.println("Final class cannot be inherited.");
	}
}

