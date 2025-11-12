package com.methods.constructors.referance;

interface Operation {
    int execute(int a, int b);
}

public class Test1 implements Operation{

	public static int add(int a,int b) {
		return a+b;
	}
	
	public static int performOperation(int a, int b, Operation operation) {
	    return operation.execute(a, b);
	}
	
	public static void main(String[] args) {
		
		int acttalResult1 = performOperation(5, 1, new Test1());
		System.out.println(acttalResult1);
		
		int actualResult =  Test1.performOperation(5,3,(a,b)->a+b);
		System.out.println(actualResult);
		
		int actalResult2 = Test1.performOperation(4, 1, Test1::add);
		System.out.println(actalResult2);
	}

	@Override
	public int execute(int a, int b) {
		// TODO Auto-generated method stub
		return a-b;
	}
}
