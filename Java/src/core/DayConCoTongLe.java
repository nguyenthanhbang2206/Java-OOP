package core;

import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class DayConCoTongLe {
	private static int n;
	private static int[] x=new int[20];
	
	private static Integer[] a=new Integer[20];
	public static boolean check() {
		int sum=0;
		for(int i=0;i<n;i++) {
			if(x[i]==1) {
				sum+=a[i];
			}
		}
		return sum%2==1;
	}
	private static void bt(int i) {
		for(int j=0;j<=1;j++) {
			x[i]=j;
			if(i==n-1) {
				if(check()) {
					for(int l=0;l<n;l++) {
						if(x[l]==1) {
							System.out.print(a[l]+" ");
						}
					}
					System.out.println();
				}
			}else bt(i+1);
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0) {
			n=sc.nextInt();
			
			
			for(int i=0;i<n;i++) {
				a[i]=sc.nextInt();
			}
			Arrays.sort(a,0,n, Collections.reverseOrder());
			bt(0);
		}
		sc.close();
	}
}
