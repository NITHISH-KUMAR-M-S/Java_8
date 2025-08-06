package com.java_8.features;

interface say {
	void said();
}

class reference {
	void saySomething() {
		System.out.println("                    .... pentagon space");
	}
}

public class MethodReference {

	public static void main(String[] args) {

		reference r = new reference();

		// with respect to lambda expression
		say s1 = () -> System.out.println("Hello welcome to....");
		s1.said();

		// with respect to method reference
		say s2 = r::saySomething;
		s2.said();
	}

}
