package com.defaults.statics.method.example;

interface Interf{
	default void m1() {
		System.out.println("Default method call");
	}
}

public class DefaultExample implements Interf{

	public static void main(String[] args) {
		DefaultExample defaultExample = new DefaultExample();
		defaultExample.m1();
	}
}
