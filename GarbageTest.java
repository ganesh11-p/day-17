package com.codegnan.OOP;

public class GarbageTest {
protected void finalize() {
	System.out.println("Garbage Collector called finalize method");
}
	public static void main(String[] args) {
		GarbageTest obj = new GarbageTest();
		obj = null;
		System.out.println("Requesting Garbage collection.....");
		System.gc();
		System.out.println("End of main");

	}

}
