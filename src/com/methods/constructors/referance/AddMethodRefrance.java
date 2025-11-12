package com.methods.constructors.referance;

interface Interf{
	public void add(int a,int b);
}

public class AddMethodRefrance {

	public static void sum(int a, int b) {
		System.out.println("Rushi"+a+b);
	}
	
	public static void main(String[] args) {
		Interf i = (a,b)->System.out.println(a+b);
		i.add(10, 20);
		
		Interf i1 = AddMethodRefrance::sum;
		i1.add(10, 2);
		
		
		
	
		
	}
}
