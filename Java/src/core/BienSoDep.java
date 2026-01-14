package core;

import java.util.Scanner;

public class BienSoDep {
	private static boolean check(String s) {
		Integer a=s.charAt(0)-'0';
		Integer b=s.charAt(1) -'0';
		Integer c=s.charAt(2)-'0';
		Integer d=s.charAt(4)-'0';
		Integer e=s.charAt(5)-'0';
		if(a<b && b<c&&c<d&&d<e) {
			return true;
		}
		else if(a==b && b==c&&c==d&&d==e) {
			return true;
		}else if(a==b&&b==c&&d==e) {
			return true;
		}else if((a==6||a==8)&&(b==6||b==8)&&(c==6||c==8)&&(d==6||d==8)&&(e==6||e==8)) {
			return true;
		}
		return false;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0) {
			String s=sc.next();
			if(check(s.substring(5))) {
				System.out.println("YES");
			}else {
				System.out.println("NO");
			}
		}
		sc.close();
	}
}
