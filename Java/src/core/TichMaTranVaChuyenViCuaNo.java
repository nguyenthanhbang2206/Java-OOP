package core;

import java.util.*;

public class TichMaTranVaChuyenViCuaNo {
	private static class Matrix{
		private int n,m;
		private int[][] a;
		public Matrix(int n, int m) {
			super();
			this.n = n;
			this.m = m;
			a=new int[n][m];
		}
		private void nextMatrix(Scanner sc) {
			for(int i=0;i<n;i++) {
				for(int j=0;j<m;j++) {
					a[i][j]=sc.nextInt();
				}
			}
		}
		private Matrix trans() {
			Matrix matrix = new Matrix(m, n);
			for(int i =0;i<this.m;i++) {
				for(int j=0;j<this.n;j++) {
					matrix.a[i][j]= this.a[j][i];
				}
			}
			return matrix;
		}
		private String mul(Matrix b) {
			int[][] res = new int[n][n];
			for(int i=0;i<n;i++) {
				for(int j=0;j<n;j++) {
					res[i][j]=0;
					for(int l=0;l<m;l++) {
						res[i][j]+=this.a[i][l]* b.a[l][j];
					}
				}
			}
			String tmp="";
			for(int i=0;i<n;i++) {
				String s="";
				for(int j=0;j<n;j++) {
					s+=res[i][j]+" ";
				}
				s+="\n";
				tmp+=s;
			}
			return tmp;
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
             int n = sc.nextInt(), m = sc.nextInt();
             Matrix a = new Matrix(n,m);
             a.nextMatrix(sc);
             Matrix b = a.trans();
             System.out.println(a.mul(b));
        }
		sc.close();
	}
}
