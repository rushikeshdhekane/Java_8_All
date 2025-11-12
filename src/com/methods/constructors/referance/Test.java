package com.methods.constructors.referance;

public class Test {

	public static void m1() {
		for(int i=0;i<10;i++) {
			System.out.println("Child Thread - 1");
		}
	}
	
	public static void main(String[] args) {

//		Runnable r = () -> {
//			for(int i=0;i<10;i++) {
//				System.out.println("Child thread");
//			}
//		};
		//instead of run method we can call our m1 method. both run() and m1() method has same argument so we call our method
		Runnable r = Test::m1;
		
		Thread t = new Thread(r);
		t.start();
		for(int i=0;i<10;i++) {
			System.out.println("Main thraed");
		}
		
	}
}
