package core;

import java.util.Scanner;

public class TichMaTranVoiChuyenViCuaNo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int tc=sc.nextInt();
		for(int t=1;t<=tc;t++) {
			int n=sc.nextInt(),m=sc.nextInt();
			int[][] a=new int[n][m];
			int[][] b=new int[m][n];
			for(int i=0;i<n;i++) {
				for(int j=0;j<m;j++) {
					a[i][j]=sc.nextInt();
				}
			}
			for(int i=0;i<n;i++) {
				for(int j=0;j<m;j++) {
					b[j][i]=a[i][j];
				}
			}
			int[][] res=new int[n][n];
			for(int i=0;i<n;i++) {
				for(int j=0;j<n;j++) {
					for(int l=0;l<m;l++) {
						res[i][j]+=a[i][l]*b[l][j];
					}
				}
			}
			System.out.println("Test "+t+":");
			for(int i=0;i<n;i++) {
				for(int j=0;j<n;j++) {
					System.out.print(res[i][j]+" ");
				}
				System.out.println();
			}
			
		}
		sc.close();
	}
}
