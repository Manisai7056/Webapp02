package com.durga;

public class Dba {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[][] mynum = {{1,2,3,4},{5,6,7,8}};
		 
		for(int i=0;i<mynum.length;++i) {
			
			for(int j=0;j<mynum[i].length;++j) {
				System.out.println(mynum[i][j]);
			}
		}
		
		int[][] myn = {{1,2,3,4},{5,6,7}};
		for (int[] row:myn) {
			for(int i : row) {
				System.out.println(i);
			}
		}
	}

}
