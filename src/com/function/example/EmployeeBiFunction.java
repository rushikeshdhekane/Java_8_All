package com.function.example;

import java.util.ArrayList;
import java.util.function.BiFunction;

class Employee {
	int eno;
	String ename;

	public Employee(int eno, String ename) {
		this.eno = eno;
		this.ename = ename;
	}

}

public class EmployeeBiFunction {

	public static void main(String[] args) 
	{
		BiFunction<Integer, String, Employee> f = (eno, ename) -> new Employee(eno, ename);

		ArrayList<Employee> l = new ArrayList<Employee>();
		l.add(f.apply(100,"Durga"));
		l.add(f.apply(200,"Ravi"));
		l.add(f.apply(300,"Shiva"));
		l.add(f.apply(400,"Pavan"));
		
		for(Employee e :l) {
			System.out.println("Employee Number :: "+e.eno);
			System.out.println("Employee Name :: "+e.ename);
		}
	}

}
