package com.durga;

public class Sample05 {
	int x = 11;
	static int y = 22;
	void m1() {
		
		System.out.println("instance method m1");
	}
	
	void m2() {
		System.out.println(x);
		m1();
		System.out.println(y);
		m3();
		System.out.println("instance method2");
	}
	void m3() {
		System.out.println("instance method m3");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println(y);
		//m3();
		Sample05 s5 = new Sample05();
		System.out.println(s5.x);
		s5.m2();
	}

}
