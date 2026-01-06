package core;

import java.util.Scanner;

public class XauNhiPhan {
	public static long fb[] = new long[100];
	public static void init() {
		fb[1]=1;fb[2]=1;
		for(int i=3;i<=92;i++) {
			fb[i]=fb[i-1]+fb[i-2];
		}
	}
	public static char find(int n,long m) {
		if(n==1) {
			return '0';
		}
		if(n==2) {
			return '1';
		}

		if(m<=fb[n-2]) {
			return find(n-2, m);
		}else {
			return find(n-1, m-fb[n-2]);
		}
	}
	public static void main(String[] args) {
		init();
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0) {
			int n=sc.nextInt();
			long m=sc.nextLong();
			System.out.println(find(n,m));
		}
		sc.close();
	}
}
