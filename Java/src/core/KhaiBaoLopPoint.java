package core;

import java.util.Scanner;

public class KhaiBaoLopPoint {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int tc=sc.nextInt();
		while(tc-->0) {
			double x1=sc.nextDouble();
			double y1=sc.nextDouble();
			double x2=sc.nextDouble();
			double y2=sc.nextDouble();
			double res=Math.sqrt(Math.pow((x1-x2), 2) + Math.pow((y1-y2), 2));
			System.out.printf("%.4f", res);
			System.out.println();
		}
		sc.close();
	}
}
