package com.lambada.use.example;

public class Test {

	public static void main(String[] args) {
		
		//to invoke lambda expression Functional interface required
		//Interface used to provide reference to lambda expression
		
		Interf interf = () -> System.out.println("Hello... By Lambada Expression");
		interf.m1();
		
		//Addition example
		Add add = (a,b) -> System.out.println("The Sum : "+(a+b));
		add.sum(10, 10);
		

	}

}
