package com.durga;

public class Sample {
	
	int rollNo;
	Sample(int x){
		rollNo = x;
	}
	void display() {
		System.out.println(rollNo);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Sample s1 = new Sample(12);
		s1.display();
		Sample s2 = new Sample(54);
		s2.display();
		Sample s3 = new Sample(56);
		s3.display();

	}

}
