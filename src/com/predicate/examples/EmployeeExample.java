package com.predicate.examples;

import java.util.ArrayList;
import java.util.function.Predicate;

class Employee{
	String name;
	double salary;
	
	public Employee(String name, double salary) {
		this.name = name;
		this.salary = salary;
	}
	
}

public class EmployeeExample {

	public static void main(String[] args) 
	{
	
		ArrayList<Employee> l = new ArrayList<>();
		l.add(new Employee("Durga", 1000));
		l.add(new Employee("Ravi", 2000));
		l.add(new Employee("Shiva", 3000));
		l.add(new Employee("Mahesh", 4000));
		l.add(new Employee("Adarsh", 5000));
		l.add(new Employee("Sagar", 6000));
		
		Predicate<Employee> p = e -> e.salary>3000;
		
		for(Employee e1 : l) {
			if(p.test(e1)) {
				System.out.println(e1.name+" : "+e1.salary);
			}
		}
	}
	
}
