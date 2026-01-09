package com.durga;

public class SmallAge {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int ages[] = {20, 22, 18, 35, 48, 26, 87, 70};
		
		//int length = ages.length;
		
		int lowestage = ages[0];
		
		for (int age:ages) {
			
			if(lowestage > age) {
				
				lowestage = age;
			}
		}
		System.out.println(lowestage);
	}

}
