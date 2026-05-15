package core;

import java.math.BigInteger;
import java.util.Scanner;

public class TongSoNguyenLon1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0) {
			String a=sc.next();
			String b=sc.next();
			BigInteger s=new BigInteger(a);
			BigInteger s2=new BigInteger(b);
			System.out.println(s.add(s2).toString());
		}
		sc.close();
	}
}
