package com.javacode;

public class Program15 {

	public static void main(String[] args) {

		SmartPhone phone = new SmartPhone();

		phone.play();
		phone.changeMusic();
	}
}

// Interface
interface Music {

	void play();

	void changeMusic();
}

// Implementing Class
class SmartPhone implements Music {

	@Override
	public void play() {
		System.out.println("Playing Music...");
	}

	@Override
	public void changeMusic() {
		System.out.println("Changing Music...");
	}
}