package core;

import java.util.Scanner;

public class ChuSo {
	public static boolean check(String s) {
		int dem=0;
		for(char c: s.toCharArray()) {
			if(c=='4'||c=='7') {
				dem++;
			}
		}
		return dem==4 || dem==7;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		if(check(s)) {
			System.out.println("YES");
		}else {
			System.out.println("NO");
		}
		sc.close();
	}
}
