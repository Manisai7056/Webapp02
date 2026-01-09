package com.durga;

public class String01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String txt = "abcdefghijklm";
		System.out.println("the length of the text string is: " + txt.length());
		
		String txt2 = "please locate where 'locate' occurs!";
		System.out.println(txt2.indexOf("locate"));
		
		String str2 = "Hello";
		int result = str2.codePointAt(0);
		System.out.println(result);
		
		String str3 = "Hello";
		int rt = str3.codePointCount(0,5);
		System.out.println(rt);
		
		
		String sr = "Hello";
		String sr1 = "Hello";
		System.out.println(sr.compareTo(sr1));
		
		
		String srr = "Hello";
		String srr1 = "hello";
		System.out.println(srr.compareToIgnoreCase(srr1));
		
		String fn = "Hello";
		String ln = "john";
		System.out.println(fn.concat(ln));

        String ff = "Hello";
        System.out.println(ff.contains("he"));
        System.out.println(ff.contains("He"));
        
        String fff = "Hello"; 
        System.out.println(fff.contentEquals("Hello"));
        
        char[] mys = {'H','e','l','l','o'};
        String mys1 = "";
        mys1 = mys1.copyValueOf (mys, 0, 5);
        System.out.println("Returned string: " +mys1);
        
        String sd = "Hello";
        System.out.println(sd.endsWith("He"));
        System.out.println(sd.endsWith("llo"));
        
        String ms = "Hello";
        String msa = "Hello";
        System.out.println(ms.compareTo(msa));
        
        
        String nm = "Hello %s! one kilobyte is %,d bytes";
        String rs = String.format(nm, "world", 1024);
        System.out.println(rs);
        
        String bt = "Hello";
        byte[] ra = bt.getBytes();
        System.out.println(ra[0]);
        
        char[] my = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};
        System.out.println(my);
        
        String mn = "Hello, world!";
        mn.getChars(7, 12, my, 4);
        System.out.println(my);
        
        String g = "Hello";
        System.out.println(g.hashCode());
        
       String f1 = "Hello planet earth,you are great planet";
       System.out.println(f1.indexOf("planet"));
       
       String frt = String.join("", "orange","apple","mango");
       System.out.println(frt);
       
       String frt1 = "Hello planet earth,you are great planet";
       System.out.println(frt1.lastIndexOf("planet"));
       
       String myst = "Hello, world";
       int rest = myst.offsetByCodePoints(3,2);
       System.out.println(rest);
       
       String mm = "Hello, world";
       String mm1 = "new world";
       System.out.println(mm.regionMatches(7, mm1, 4, 5));
       
       
       String stm = "This is w3school";
       String regex = "is";
       System.out.println(stm.replaceFirst(regex, "at"));
       
       
       String tt = "Hello";
       char[] myarr = tt.toCharArray();
       System.out.println(myarr[0]);
       
       
       
	}

}
