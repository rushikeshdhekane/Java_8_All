package com.oops.overriding;

class P{
	public void property() {
		System.out.println("Cash Land Gold");
	}
	
	public void marry() {
		System.out.println("Shubha laxmi");
	}
}

class C extends P{

	public void marry() {
		System.out.println("Nayantara Trisha");
	}
}
public class Test1 {
	
	public static void main(String[] args) {
		P p = new C();  //compiler check refrance P contain marry method or not and JVM check object contain marry method or not
						//and run this object method resolution on runtime object	
		p.marry();
	}
	
}
