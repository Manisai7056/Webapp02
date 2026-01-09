package com.durga;

public class String04 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int countdown =3;
		
		while(countdown > 0) {
			System.out.println(countdown);
			countdown--;
		}
		System.out.println("Happy newyear!");
		
		int dice = 1;
		 while(dice <= 6) {
			 
			 if(dice < 6) {
				 System.out.println("No Yatze");
			 }
			 else {
				 System.out.println("Yatze");
			 }
			 dice = dice +1;
		 }
		
	}
	
}
