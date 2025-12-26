package core;

import java.util.Scanner;

public class SoDep3 {
	public static boolean check(String s) {
		String reverse=new StringBuilder(s).reverse().toString();
		if(!reverse.equals(s)) {
			return false;
		}
		
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i) != '2' && s.charAt(i) != '3'&& s.charAt(i) != '5'&& s.charAt(i) != '7') {
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		Scanner sc=	new Scanner(System.in);
		int tc=sc.nextInt();
		while(tc-->0) {
			String s=sc.next();
			if(check(s)==true) {
				System.out.println("YES");
			}else {
				System.out.println("NO");
			}
		}
		sc.close();
	}
}
