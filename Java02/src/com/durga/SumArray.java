package com.durga;

public class SumArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] myarr = {1,5,10,15};
		
		int sum = 0;
		int i;
		
		for ( i=0; i<myarr.length;i++) {
			
			sum += myarr[i];
		}
		
		System.out.println("The sum is:" + sum);
		
		String sd = "Hello";
		char[] ch = sd.toCharArray();
		
		for (char k : ch) {
			System.out.println(k);
		}
	}

}
