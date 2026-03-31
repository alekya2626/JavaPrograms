package com.logicalStatementsLoops;

import java.util.Scanner;

public class SumOfNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number :");
		int sum = 0;
		int num = sc.nextInt();
		for(int i = 1; i <= num ; i++) {
			sum = sum+i;
		}
		System.out.println("Sum of numbers :"  +sum);
		sc.close();

	}

}
