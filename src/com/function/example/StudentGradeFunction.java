package com.function.example;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

class Student {
	String name;
	int mark;

	public Student(String name, int mark) {
		this.name = name;
		this.mark = mark;
	}

}

public class StudentGradeFunction {

	public static void main(String[] args) {
		Function<Student, String> f = s -> {
			int marks = s.mark;
			String grade = "";

			if (marks >= 80)
				grade = "A[Distinction]";
			else if (marks >= 60)
				grade = "B[First Class]";
			else if (marks >= 50)
				grade = "C[Second class]";
			else if (marks >= 35)
				grade = "D[Pass Class]";
			else
				grade = "E[Failed]";

			return grade;
		};

		Predicate<Student> p = s -> s.mark >= 60;

		Consumer<Student> c = s1 -> {
			System.out.println("Student Name : " + s1.name);
			System.out.println("Student Mark : " + s1.mark);
			System.out.println("Student Grade : " + f.apply(s1));
		};

		Student[] s = { new Student("Durga", 100), new Student("Sunny", 65), new Student("Bunny", 55),
				new Student("Chinny", 45), new Student("Vinny", 25) };

		for (Student s1 : s) {
			if (p.test(s1)) {
				c.accept(s1);
			}

		}

	}
}
