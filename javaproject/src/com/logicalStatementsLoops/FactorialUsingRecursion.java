package com.logicalStatementsLoops;

import java.util.Scanner;

public class FactorialUsingRecursion {

	static long findFact(int n) {
		if (n == 1) {
			return 1;
		}
		return n * findFact(n - 1);
	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int n = sc.nextInt();
		System.out.println("Factorial is : " + findFact(n));
		sc.close();
	}
}
