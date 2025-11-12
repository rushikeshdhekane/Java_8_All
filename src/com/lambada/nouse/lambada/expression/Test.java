package com.lambada.nouse.lambada.expression;

public class Test {

	public static void main(String[] args) {
		
		//normal call
		Demo demo = new Demo();
		demo.m1();
		
		//Parent can hold child object so Interface is parent it can hold implementation class object
		Interf interf = new Demo();
		interf.m1();
		
		//Functional interface use to call lambada expression
		//instead of all these mess use lambada for single Abstract method in that interface
		Interf interf1 = () -> "Hii";
		interf1.m1();
		
		//parent can hold child
		Test test= new Test();
		Interf interf2 = test.hii();
		System.out.println(interf2.m1());
		

	}
	//it means it provide implementation of m1 method inside so he return that interface
	public Interf hii() {
		return ()->{
			String a ="Rushikesh";
			return a;
		};
	}
	

}
