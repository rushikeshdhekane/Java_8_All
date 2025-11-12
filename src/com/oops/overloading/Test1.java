package com.oops.overloading;

public class Test1 {

	public void m1(int i) {
		System.out.println("int args method call");
	}
	
	public void m1(float f) {
		System.out.println("float args method call");
	}
	
	public static void main(String[] args) {
		Test1 test1 = new Test1();
		test1.m1('a'); //int char convert int int
		test1.m1(10l); //float convert into float
		
	}
}
