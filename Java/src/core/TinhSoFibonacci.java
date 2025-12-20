package core;

import java.util.Scanner;

public class TinhSoFibonacci {
	public static long fb[] = new long[100];
	public static void init() {
		fb[0]=0;fb[1]=1;
		for(int i=2;i<=92;i++) {
			fb[i]=fb[i-1]+fb[i-2];
		}
	}
	
	public static void main(String[] args) {
		init();
		Scanner sc = new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0) {
			int n=sc.nextInt();
			System.out.println(fb[n]);
		}
		sc.close();
	}
}
