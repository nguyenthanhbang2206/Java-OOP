package core;

import java.math.BigInteger;
import java.util.Scanner;


public class HieuSoNguyenLon1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		for(int i=1;i<=t;i++) {
			BigInteger a=sc.nextBigInteger();
			BigInteger b=sc.nextBigInteger();
			int max=a.max(b).toString().length();
			String res=a.subtract(b).abs().toString();
			int len=res.length();
			int r=max-len;
			for(int j=0;j<r;j++) {
				res="0"+res;
			}
			System.out.println(res);
		}
		
		sc.close();
	}
}
