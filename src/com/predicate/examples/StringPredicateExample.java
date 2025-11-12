package com.predicate.examples;

import java.util.function.Predicate;

public class StringPredicateExample {

	public static void main(String[] args) {
		Predicate<String> p =s->s.length()>5;
		System.out.println(p.test("Rushikesh"));
		
		String[] s = {"Rushi","ab","Renuka","Sampada"};
		for(String s1: s) {
			if(p.test(s1)) {
				System.out.println(s1);
			}
		}
	}
}
