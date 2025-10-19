package com.codegnan.operatorexamples;

import java.util.Scanner;

public class LeapyearCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new  Scanner(System.in);
		System.out.println("Enter a number");
		int year = sc.nextInt();
		if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0 )) {
			System.out.println(year + " is a Leap Year");
		} else {
			System.out.println(year + " is Not a leap year");
		}
		sc.close();
		}

	}


