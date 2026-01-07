package core;

import java.util.Scanner;

public class DaoTu {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int tc=sc.nextInt();
		sc.nextLine();
		while(tc-->0) {
			String[] s=sc.nextLine().trim().split("\\s+");
			for(String item:s) {
				StringBuilder sb=new StringBuilder(item);
				System.out.print(sb.reverse().toString()+ " ");
			}
			System.out.println();
		}
		sc.close();
	}
}
