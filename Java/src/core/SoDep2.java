package core;

import java.util.Scanner;

public class SoDep2 {
	public static boolean check(String s) {
		String reverse=new StringBuilder(s).reverse().toString();
		if(!reverse.equals(s)) {
			return false;
		}
		if(s.charAt(0) != '8' || s.charAt(s.length()-1) !='8') {
			return false;
		}
		int sum=0;
		for(int i=0;i<s.length();i++) {
			sum+=s.charAt(i)-'0';
		}
		return sum%10==0;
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
