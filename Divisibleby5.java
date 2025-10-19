package com.codegnan.operatorexamples;

import java.util.Scanner;

public class Divisibleby5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int number = sc.nextInt();
		String result = (number % 5 == 0) ? "Divisible by 5" : "Not divisible by 5";
		System.out.println(number + "is" + result);
        sc.close();
	}

}
