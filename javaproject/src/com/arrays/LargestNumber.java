package com.arrays;

import java.util.Scanner;

public class LargestNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number :");
		int n = sc.nextInt();
		System.out.println("Enter Elements");
		int arr[] = new int[n];

		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		
		int largest = arr[0];
		for(int i = 0 ; i < n ; i++) {
			if(arr[i]> largest) {
				largest = arr[i];
			}
		}
		
		System.out.println("The Largest Number is :"+largest);
		System.out.println("Main Method Ended");
       sc.close();
	}

}
