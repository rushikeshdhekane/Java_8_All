package com.oops.overloading;

class Animal{
	
}

class Monkey extends Animal{
	
}

public class Test2 {
	
	public void m1(Animal a) {
		System.out.println("Animal method");
	}
	
	public void m1(Monkey m) {
		System.out.println("Monkey method");
	}
	
	public static void main(String[] args) {
		Test2 test2 = new Test2();
		
		Animal a = new Animal();
		test2.m1(a);
		
		Monkey m = new Monkey();
		test2.m1(m);
		
		Animal a1 = new Monkey();  // method resolution on refrance type
		test2.m1(a1);
	}
}
