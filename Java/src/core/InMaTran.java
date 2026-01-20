package core;

import java.util.Scanner;

public class InMaTran {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int tc=sc.nextInt();
		while(tc-->0) {
			int n=sc.nextInt();
			int[][] a = new int[n][n];
			for(int i=0;i<n;i++) {
				for(int j=0;j<n;j++) {
					a[i][j]=sc.nextInt();
				}
			}
			boolean ok=true;
			for(int i=0;i<n;i++) {
				if(ok==true) {
					for(int j=0;j<n;j++) {
						System.out.print(a[i][j]+" ");
					}
				}else {
					for(int j=n-1;j>=0;j--) {
						System.out.print(a[i][j]+" ");
					}
				}
				ok=!ok;
			}
			System.out.println();
		}
		
		sc.close();
	}
}

