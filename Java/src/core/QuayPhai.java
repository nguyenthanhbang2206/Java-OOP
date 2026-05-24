package core;

import java.util.Scanner;

public class QuayPhai {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0) {
			int n=sc.nextInt();
			int[] a=new int[n+1];int[] b=new int[n+1];
			for(int i=1;i<=n;i++) {
				a[i]=i;
			}
			for(int i=1;i<=n;i++) {
				b[i]=sc.nextInt();
			}
			int x=n-b[1]+1;
			if(x==n) {
				System.out.println(0);
			}else {
				System.out.println(x);
			}
			
		}
		sc.close();
	}
}
