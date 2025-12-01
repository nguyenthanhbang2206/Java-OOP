package core;

import java.util.Scanner;

public class TinhLuyThua {
	public static final int MOD = (int)1e9+7;
	public static long powmod(long a, long b) {
		if(b==0) {
			return 1;
		}
		long x=powmod(a,b/2);
		if(b%2==1) {
			return ((x%MOD * x%MOD) * (a%MOD))%MOD;
		}else {
			return (x%MOD * x%MOD)%MOD;
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		while(true) {
			long a=sc.nextLong();
			long b=sc.nextLong();
			if(a==0&&b==0) {
				break;
			}
			System.out.println(powmod(a,b));
		}
		sc.close();
	}
}
