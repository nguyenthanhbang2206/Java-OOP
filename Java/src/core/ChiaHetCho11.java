package core;

import java.math.BigInteger;
import java.util.Scanner;

public class ChiaHetCho11 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0) {
			String a=sc.next();
			BigInteger s=new BigInteger(a);
			BigInteger res= s.mod(BigInteger.valueOf(11));
			if(res.equals(BigInteger.ZERO)) {
				System.out.println(1);
			}else {
				System.out.println(0);
			}
		}
		sc.close();
	}
}
