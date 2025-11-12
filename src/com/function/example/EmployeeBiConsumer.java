package com.function.example;

import java.util.ArrayList;
import java.util.function.BiConsumer;
import java.util.function.LongUnaryOperator;

class Emp {
	String name;
	int salary;

	public Emp(String name, int salary) {
		this.name = name;
		this.salary = salary;
	}

}

public class EmployeeBiConsumer {

	public static void main(String[] args) {
		ArrayList<Emp> l = new ArrayList<>();
		populate(l);
		BiConsumer<Emp, Integer> c = (e, d) -> e.salary = e.salary + d;
		
		for(Emp e :l) {
			c.accept(e, 500);
		}
		
		l.stream().forEach(e->{
			System.out.println("Employee name :: "+e.name);
			System.out.println("Salary :: "+e.salary);
			System.out.println("\n");
		});
	}

	private static void populate(ArrayList<Emp> l) {
		l.add(new Emp("Durga", 1000));
		l.add(new Emp("Sunny", 2000));
		l.add(new Emp("Bunny", 3000));
	}

}
