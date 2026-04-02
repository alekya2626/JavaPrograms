package com.arrays;

import java.util.Scanner;

public class SmallestNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number :");
		int n = sc.nextInt();
		System.out.println("Enter Elements");
		int arr[] = new int[n];

		for (int i = 0; i < n; i++) {
			arr[i] = sc.nextInt();
		}
		
		int smallest = arr[0];
		
		for(int i = 1; i < n; i++) {
			if(arr[i]<smallest) {
				smallest = arr[i];
			}
		}
		System.out.println("The Smallest Number is :"+smallest);
		
//		System.out.println("Finding Middle Number");
		int mid = arr[n/2];
		System.out.println("Middle Number is :" +mid);
		
		
         sc.close();
	}

}
