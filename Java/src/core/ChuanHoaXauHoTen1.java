package core;

import java.util.Scanner;

public class ChuanHoaXauHoTen1 {
	public static String change(String s) {
		return s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase();
	}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int tc=sc.nextInt();
		sc.nextLine();
		while(tc-->0) {
			String s=sc.nextLine().trim();
			String[] a=s.split("\\s+");
			StringBuilder sb=new StringBuilder("");
			for(String i:a) {
				sb.append(change(i)+" ");
			}
			System.out.println(sb.toString());
		}
		sc.close();
	}
}
