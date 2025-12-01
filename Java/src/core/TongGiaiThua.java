package core;

import java.util.Scanner;

public class TongGiaiThua {
	public static long gt(int n) {
		long res=1;
		for(int i=1;i<=n;i++) {
			res*=i;
		}
		return res;
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		long res=1;
		for(int i=2;i<=n;i++) {
			res+=gt(i);
		}
		System.out.println(res);
		sc.close();
	}
}
