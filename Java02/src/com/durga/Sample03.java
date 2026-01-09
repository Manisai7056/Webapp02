package com.durga;

public class Sample03 {
	int x = 11;
	static int y = 22;
	void show() {
		System.out.println(x);
		System.out.println(y);
	}
	static void display() {
	//	System.out.println(x);
		System.out.println(y);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Sample03 s1 = new Sample03();
		s1.show();
		Sample03.display();
	}

}
