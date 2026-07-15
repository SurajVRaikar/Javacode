package com.javacode;

public class Program3 {

	int varDefault = 10;
	public int varPublic = 20;
	private int varPrivate = 30;
	protected int varProtected = 40;

	public int getVarProtected() {
		return varProtected;
	}

	public void setVarProtected(int varProtected) {
		this.varProtected = varProtected;
	}

	void methodDefault() {
		System.out.println("Default Access");
		System.out.println("Default Variable : " + varDefault);
	}

	public void methodPublic() {
		System.out.println("Public Access");
		System.out.println("Public Variable : " + varPublic);
	}

	private void methodPrivate() {
		System.out.println("Private Access");
		System.out.println("Private Variable : " + varPrivate);
	}

	protected void methodProtected() {
		System.out.println("Protected Access");
		System.out.println("Protected Variable : " + varProtected);
	}

	public static void main(String[] args) {

		Program3 obj = new Program3();

		obj.methodDefault();
		obj.methodPublic();
		obj.methodPrivate();
		obj.methodProtected();

		System.out.println("Getter Value : " + obj.getVarProtected());

		obj.setVarProtected(100);

		System.out.println("Updated Protected Value : " + obj.getVarProtected());
	}
}