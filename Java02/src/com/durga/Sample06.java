package com.durga;

public class Sample06 {
	
	public static void main(String[] args) {
		
		String str = "hello";
		
		char[] chArr = str.toCharArray();
		for(int i = chArr.length-1; i>=0;i--) {
			System.out.print(chArr[i]);
		}
		
		System.out.println("");
		
		for (int i = str.length()-1; i>=0;i--) {
			System.out.print(str.charAt(i));
		}
		

	}

}
