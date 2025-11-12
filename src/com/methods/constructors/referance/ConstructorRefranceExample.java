package com.methods.constructors.referance;

class Sample{
	Sample() {
		System.out.println("Sample class constructor executed");
	}
}

interface Interf1{
	public Sample get();
}

public class ConstructorRefranceExample {

	public static void main(String[] args) {
		Interf1 i = Sample::new;   //constructor refrance
		
		Sample s1 = i.get();
		
	}
}
