package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigInteger;
import java.util.Scanner;

public class TachDoiVaTinhTong {
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(new File("DATA.in"));
		String s=sc.next();
		while(s.length() > 1) {
			int n=s.length() / 2;
			BigInteger x = new BigInteger(s.substring(0, n));
			BigInteger y = new BigInteger(s.substring(n));
			BigInteger res=x.add(y);
			System.out.println(res);
			s=res.toString();
		}
		
		sc.close();
	}
}
