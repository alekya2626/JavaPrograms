package com.logicalStatementsLoops;

import java.util.Scanner;

public class FactorsOfNNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter A Number");
		int num = sc.nextInt();
         System.out.println("Factors are");
		for (int i = 1; i <= num / 2; i++) {
			if (num % i == 0) {
				System.out.print( i + " ");
			}
		}
      sc.close();
	}

}
