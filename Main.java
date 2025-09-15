package com.codegnan.OOP;

public class Main {

	public static void main(String[] args) {
		//object creation 
		Box mybox1 = new Box(2.0,3.0,6.0);
		double vol ;
		vol = mybox1.height*mybox1.depth*mybox1.width;
		System.out.println(vol);
		
		
		Box mybox2 = new Box(5.0,6.0,4.0);
		vol = mybox2.height*mybox2.depth*mybox2.width;
		System.out.println(vol);

	}

}
