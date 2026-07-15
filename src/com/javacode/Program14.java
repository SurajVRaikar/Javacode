package com.javacode;

public class Program14 {

	public static void main(String[] args) {

		Square s = new Square();
		Rectangle r = new Rectangle();

		s.calArea();
		s.show();

		System.out.println();

		r.calArea();
		r.show();
	}
}

// Abstract Class
abstract class Shape {

	double area;

	abstract void calArea();

	void show() {
		System.out.println("Area = " + area);
	}
}

// Square Class
class Square extends Shape {

	int side = 5;

	@Override
	void calArea() {
		area = side * side;
		System.out.println("Area of Square");
	}
}

// Rectangle Class
class Rectangle extends Shape {

	int length = 8;
	int breadth = 4;

	@Override
	void calArea() {
		area = length * breadth;
		System.out.println("Area of Rectangle");
	}
}