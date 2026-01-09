package com.durga;

public class Sample07 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String str = "$ja!va$&st%ar";
		
		String pln = str.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(pln);
		
	}

}
