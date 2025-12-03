package core;

import java.math.BigInteger;
import java.util.Scanner;

public class BoiSoChungNhoNhat {
	public static BigInteger lcm(BigInteger a, BigInteger b) {
		return a.multiply(b).divide(a.gcd(b));
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0) {
			BigInteger a=sc.nextBigInteger();
			BigInteger b=sc.nextBigInteger();
			System.out.println(lcm(a,b));
		}
		sc.close();
	}
}
