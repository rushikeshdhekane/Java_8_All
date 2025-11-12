package com.hashmap.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class HashmapEqualsExample {

	public static void main(String[] args) {
		
		Employee e1 = new Employee(1);
		Employee e2 = new Employee(1);
		
		Map<Employee, String> map = new HashMap<>();
		map.put(e1, "ravi");
		map.put(e2,"Rushi");
		
		System.out.println(map.size());
		map.entrySet().forEach(a->System.out.println(a.hashCode()));
		
		Integer i1 = 1;
		Integer i2 = 1;
		Map<Integer, String> map1 = new HashMap<>();
		map1.put(i1, "one");
		map1.put(i2, "one");
		
		System.out.println(map1.size());
		
	}
}

class Employee{
	int id;

	public Employee(int id) {
		this.id = id;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return id == other.id;
	}
	
	
	
}

