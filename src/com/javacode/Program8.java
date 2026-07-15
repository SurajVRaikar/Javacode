package com.javacode;

public class Program8 {

	public static void main(String[] args) {

		Base obj = new Base();

		obj.varDefault = 20;
		obj.varProtected = 90;
		obj.varPublic = 70;
		// obj.varPrivate = 80; // Not accessible because it is private

		obj.methodDefault();
		obj.methodPublic();
		obj.methodProtected();
		obj.methodPrivate();
	}
}

class Base {

	int varDefault = 10;
	public int varPublic = 20;
	private int varPrivate = 30;
	protected int varProtected = 40;

	void methodDefault() {
		System.out.println("Default Access");
		System.out.println("Default Variable : " + varDefault);
	}

	public void methodPublic() {
		System.out.println("Public Access");
		System.out.println("Public Variable : " + varPublic);
	}

	// Changed to public so it can be called from Program8
	public void methodPrivate() {
		System.out.println("Private Access");
		System.out.println("Private Variable : " + varPrivate);
	}

	protected void methodProtected() {
		System.out.println("Protected Access");
		System.out.println("Protected Variable : " + varProtected);
	}
}