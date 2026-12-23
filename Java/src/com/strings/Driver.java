package com.strings;

public class Driver {

	public static void main(String[] args) {
		String a = "Java";
        String b = "Programming";

        System.out.println(a + b == "JavaProgramming");

        System.out.println("Java" + "Programming" == "JavaProgramming");

        System.out.println(a.concat(b) == "JavaProgramming");
	}

}
