package com.execeptionExample;

class P
{
	public void m1() {
		
	}
}

class C extends P
{
	public void m2() {
		
	}
}

public class InheritanceExample {
	public static void main(String[] args) {
		
		P p = new P();
		p.m1();
		
		C c = new C();
		c.m1();
		c.m2();
		
		P p1 = new C();
		p1.m1();
		
		
	}
}
