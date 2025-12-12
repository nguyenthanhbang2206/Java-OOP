package core;

import java.util.Scanner;

public class UocSoChiaHetCho2 {
	public static int count(int n) {
		int res=0;
		for(int i=2;i<=Math.sqrt(n);i++) {
			if(n%i==0) {
				if(i%2==0) {
					res++;
					
				}
				if(i!=n/i && (n/i)%2==0) {
					res++;
				}
			}
		}
		if(n!=1 && n%2==0) {
			res++;
		}
		return res;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0) {
			int n=sc.nextInt();
			System.out.println(count(n));
		}
		sc.close();
	}
}
