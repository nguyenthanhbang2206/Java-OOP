package core;

import java.util.Scanner;

public class KiemTraSoFibonacci {
	public static long fb[] = new long[100];
	public static void init() {
		fb[0]=0;fb[1]=1;
		for(int i=2;i<=93;i++) {
			fb[i]=fb[i-1]+fb[i-2];
		}
	}
	
	public static void main(String[] args) {
		init();
		Scanner sc = new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0) {
			long n=sc.nextLong();
			boolean ok=false;
			for(int i=0;i<=93;i++) {
				if(fb[i]==n) {
					ok=true;
					System.out.println("YES");
					break;
				}
			}
			if(!ok) {
				System.out.println("NO");
			}
		}
		sc.close();
	}
}
