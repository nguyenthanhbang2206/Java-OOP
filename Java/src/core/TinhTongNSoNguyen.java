package core;

import java.util.Scanner;

public class TinhTongNSoNguyen {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int tc=sc.nextInt();
		while(tc-- >0) {
			int n=sc.nextInt();
			System.out.println((long)n*(n+1) / 2);
			
		}
		sc.close();
	}
}
