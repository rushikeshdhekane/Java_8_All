package com.defaults.statics.method.example;

interface Interf1{
	public static void m1() {
		System.out.println("Interfae static method");
	}
}

public class StaticExample {
	
	//Interface static call directly using interface name. 
	//This method no way related to object so we called using Interface name & without implements
	public static void main(String[] args) {
		Interf1.m1();
	}
}
