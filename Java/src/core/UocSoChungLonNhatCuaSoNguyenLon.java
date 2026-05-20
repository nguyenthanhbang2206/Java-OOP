package core;

import java.math.BigInteger;
import java.util.Scanner;

public class UocSoChungLonNhatCuaSoNguyenLon {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		for(int i=1;i<=t;i++) {
			BigInteger a=sc.nextBigInteger();
			BigInteger b=sc.nextBigInteger();
			
			System.out.println(a.gcd(b).toString());
		}
		
		sc.close();
	}
}
