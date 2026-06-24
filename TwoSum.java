package com;

//   TWO SUM : Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.

public class TwoSum {
	
	
	public static void main(String[] args) {
		
		int [] arr = {1,3,4,2};
		int target = 6;
		
		
		for (int i = 0; i < arr.length; i++) {
		
		
		for (int j = arr.length-1; j > 0; j--) {
			
			if(arr[j]+arr[i] == target && i != j ) {
				
			System.out.println(i  +" , "+  j);
			}
		}
		
		}
	}
}
