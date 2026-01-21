package core;

import java.util.Scanner;

public class LietKeToHop2 {
	public static int n, m, dem;
	public static int[] x=new int[20];
	public static void bt(int i) {
		for(int j=x[i-1]+1;j<=n-m+i;j++) {
			x[i]=j;
			if(i==m) {
				dem++;
				for(int l=1;l<=m;l++) {
					System.out.print(x[l]);
				}
				System.out.print(" ");
			}else {
				bt(i+1);
			}
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		m=sc.nextInt();
		dem=0;
		bt(1);
		System.out.println();
		System.out.println("Tong cong co "+ dem +" to hop");
		sc.close();
	}
}
