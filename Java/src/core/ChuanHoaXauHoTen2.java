package core;

import java.util.Scanner;

public class ChuanHoaXauHoTen2 {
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
			for(int i=1;i<a.length;i++) {
				sb.append(change(a[i]));
				if(i==a.length-1) {
					sb.append(", ");
				}else {
					sb.append(" ");
				}
			}
			sb.append(a[0].toUpperCase());
			System.out.println(sb.toString());
		}
		sc.close();
	}
}
