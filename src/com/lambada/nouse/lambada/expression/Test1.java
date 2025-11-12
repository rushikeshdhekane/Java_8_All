package com.lambada.nouse.lambada.expression;

public class Test1 {
	
	public static void main(String[] args) {
		Test1 test1 = new Test1();
		Interf interf = test1.m1Impl();
		System.out.println(interf.m1());
	}
	
	public Interf m1Impl() {
		return ()->{
			String a = "Rushikesh";
			return a;
		};
	}

}
