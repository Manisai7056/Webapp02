package com.durga;

public class Strln {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	String ostr = "Hello";
	String rstr = "";
	
	for(int i=0; i < ostr.length(); i++) {
		
		rstr = ostr.charAt(i) + rstr;
	}
	
		System.out.println("reversed string: "+ rstr);
	}

}
