package core;

import java.util.Scanner;

public class XauDoiXung {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t=sc.nextInt();
		sc.nextLine();
		while(t-->0) {
			String s=sc.nextLine();
			int x=0;
			int l=0, r=s.length()-1;
			while(l<r) {
				if(s.charAt(l)!=s.charAt(r)) {
					x++;
				}
				l++;r--;
			}
			if(s.length()%2==1 &&x<=1) {
				System.out.println("YES");
			}else if(s.length() % 2==0 && x==1) {
				System.out.println("YES");
			}else {
				System.out.println("NO");
			}
		}
		sc.close();
	}
}
