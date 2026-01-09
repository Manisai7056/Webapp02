package com.durga;

public class Sample04 {
	
	int x;
	static int y;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       
		Sample04 s1 = new Sample04();
		s1.x++;
		s1.y++;
		System.out.println(s1.x+":"+s1.y);
		Sample04 s2 = new Sample04();
		s2.x++;
		s2.y++;
		System.out.println(s2.x+":"+s2.y);
	}

}
