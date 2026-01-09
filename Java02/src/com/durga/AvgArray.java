package com.durga;

public class AvgArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int[] ages = {20,22,18,35,48,26,87,70};
		
		float avg, sum = 0;
		
		int length = ages.length;
		
		for (int age: ages) {
			
			sum = sum+age;
		}
		
		avg = sum/length;
		
		System.out.println("The avg age:" + avg);
		
	}

}
