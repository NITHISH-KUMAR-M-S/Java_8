package com.java_8.features;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@FunctionalInterface
interface Calculation {
	int calculate(int a, int b);
}

interface Calculation1 {
	void calculate1(int a, int b);
}

public class Operation {

	public static void main(String[] args) {

		Calculation add = (x, y) -> {
			return x + y;
		};
		System.out.println("Addition is: " + add.calculate(10, 20));

		Calculation sub = (x, y) -> x - y;
		System.out.println("Subtraction is: " + sub.calculate(3, 4));

		Calculation multi = (x, y) -> x * y;
		System.out.println("Multiplication is: " + multi.calculate(3, 4));

		Calculation div = (x, y) -> x / y;
		System.out.println("Division is: " + div.calculate(15, 3));
		
		System.out.println(); 
		
		Calculation1 sum = (x, y) -> {
			System.out.println("Sum is: " + (x + y));
		};
		sum.calculate1(20, 30);

		Calculation1 sub2 = (x, y) -> {
			System.out.println("Sub is: " + (x - y));
		};
		sub2.calculate1(5, 4);

		Calculation1 multi2 = (x, y) -> {
			System.out.println("Multi is: " + (x * y));
		};
		multi2.calculate1(5, 2);

		Calculation1 div2 = (x, y) -> {
			System.out.println("Div is: " + (x / y));
		};
		div2.calculate1(12, 3);
		
		
		List<String> name = Arrays.asList("Vinay","Nithish","Rajesh","Manoj");
		
		Collections.sort(name, (a, b) -> a.compareTo(b));
		System.out.println(name);
		
	}

}
