package com.codegnan.operatorexamples;

import java.util.Scanner;

public class CharToASCII {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the character");
		char ch = sc.next().charAt(0);
		int asciivalue = (int)ch;
		System.out.println(asciivalue);
		sc.close();

	}

}
