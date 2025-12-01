package core;

import java.util.Scanner;

public class HinhChuNhat {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		long cd = sc.nextInt();
		long cr = sc.nextInt();
		if(cd<=0 || cr <= 0) {
			System.out.print(0);
		}
		else {
			System.out.print( (cd+cr)*2 + " " + cd * cr);
		}
		sc.close();
	}
}
