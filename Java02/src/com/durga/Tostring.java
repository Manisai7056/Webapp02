package com.durga;

public class Tostring {
	String name;
	int rollno;
	
    Tostring(String name, int rollno){
    	this.name = name;
    	this.rollno = rollno;
    	
    }
	public static void main(String[] args) {
		
	 Tostring t1 = new Tostring("durga",101);
	 System.out.println(t1);
	 
	}
}
