package com.durga;

public class String02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
	/*	for(int i=1;i<=2;i++) {
			System.out.println("outer: " + i);
			System.out.println("-------------");
			
			for(int j=1;j<=3;j++) {
				System.out.println("inner: " + j);
			}
		}  */
		
		//for each loop
		
	/*	String[]  cars = {"volvo","BMW","Ford","Mazda"};
		for (String i : cars) {
			System.out.println(i);
		}*/
		
		for (int i=0;i<=10;i++) {
			
			if (i==4) {
				break;
			}
			System.out.println(i);	
		} 
		
		System.out.println("-------------");
		
		for (int i=0;i<10;i++) {
			
			if(i==4) {
				
				continue;
			}
			
			System.out.println(i);
		}
		
	}

}
