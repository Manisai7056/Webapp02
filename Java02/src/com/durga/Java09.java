package com.durga;

public class Java09 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String str = "programming";
		
		StringBuilder sb1 = new StringBuilder();
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			int idx = str.indexOf(ch, i+1);
			if(idx== -1) {
				sb1.append(ch);
			}
		}
		System.out.println(sb1);
	}

}
