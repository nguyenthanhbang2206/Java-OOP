package core;

import java.util.Scanner;

public class DienThoaiCucGach {
	
	private static boolean check(String s) {
		String number="";
		for(char c : s.toCharArray()) {
			c=Character.toLowerCase(c);
			if(c=='a' || c=='b'||c=='c') {
				number+='2';
			}else if(c=='d' || c=='e'||c=='f') {
				number+='3';
			}else if(c=='g' || c=='h'||c=='i') {
				number+='4';
			}else if(c=='j' || c=='k'||c=='l') {
				number+='5';
			}else if(c=='m' || c=='n'||c=='o') {
				number+='6';
			}else if(c=='p' || c=='q'||c=='r'||c=='s') {
				number+='7';
			}else if(c=='t' || c=='u'||c=='v') {
				number+='8';
			}else if(c=='w' || c=='x'||c=='y'||c=='z') {
				number+='9';
			}
		}
		String rev = new StringBuilder(number).reverse().toString();
		return number.equals(rev);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		while(n-->0) {
			String s=sc.next();
			if(check(s)) {
				System.out.println("YES");
			}else {
				System.out.println("NO");
			}
		}
		sc.close();
	}
}
