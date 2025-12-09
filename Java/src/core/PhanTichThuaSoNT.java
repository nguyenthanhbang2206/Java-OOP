package core;

import java.util.Scanner;

public class PhanTichThuaSoNT {
	public static void pt(int n) {
		
		for(int i=2;i<=Math.sqrt(n);i++) {
			if(n%i==0) {
				int d=0;
				while(n%i==0) {
					d++;
					n/=i;
				}
				System.out.print(i+"("+d+") ");
			}
		}
		if(n!=1) {
			System.out.print(n+"(1)");
		}
		System.out.println();
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t=sc.nextInt();
		for(int i=1;i<=t;i++) {

			int n=sc.nextInt();
			System.out.print("Test " + i+": ");
			pt(n);
		}
		sc.close();
	}
}
