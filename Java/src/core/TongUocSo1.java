package core;

import java.util.Scanner;

public class TongUocSo1 {
	public static long tong(int n) {
		long res=0;
		for(int i=2;i<=Math.sqrt(n);i++) {
			if(n%i==0) {
				while(n%i==0) {
					res+=i;
					n/=i;
				}
			}
		}
		if(n!=1) {
			res+=n;
		}
		return res;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t=sc.nextInt();
		long sum=0;
		while(t-->0) {
			int n=sc.nextInt();
			sum+=tong(n);
		}
		System.out.println(sum);
		sc.close();
	}
}
