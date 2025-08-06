package com.java_8.features;

@FunctionalInterface
interface Demo{
	void display();
}

public class Test {

	public static void main(String[] args) {
		
		Demo d1= new Demo() {

			@Override
			public void display() {
				System.out.println("Happy Frinendship Day..!");
				
			}
			
		};
		
		d1.display();
		
		Demo d2 = () -> {
			System.out.println("This is Lambda Exprection in java8 feature..!");
		};
		
		d2.display();
	}
}
