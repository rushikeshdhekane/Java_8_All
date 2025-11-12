package com.generic.study;

class Gen<T>
{
	T obj;

	public Gen(T obj) {
		this.obj = obj;
	}
	
	public void show() {
		System.out.println("The type obj ob is :: "+obj.getClass().getName());
	}
	
	public T getOb() {
		return obj;
	}
}

public class CreateOwngenericClass {

	public static void main(String[] args) 
	{
		Gen<String> gen = new Gen<String>("durga");
		gen.show();
		System.out.println(gen.getOb());
		
		Gen<Integer> gen1 = new Gen<Integer>(10);
		gen1.show();
		System.out.println(gen1.getOb());
		
		Gen<Double> gen2 = new Gen<Double>(10.5);
		gen2.show();
		System.out.println(gen2.getOb());
		
	}
	
}



