package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class TinhTong {
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(new File("DATA.in"));
		long sum=0;
		while(sc.hasNext()) {
			String s=sc.next();
			try {
				Integer x = Integer.parseInt(s);
				sum+=(long)x;
			} catch (Exception e) {
				// TODO: handle exception
			}
		}
		System.out.println(sum);
		sc.close();
	}
}
