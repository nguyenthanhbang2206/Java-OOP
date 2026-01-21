package core;

import java.util.Scanner;

public class SxChen {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] a= new int[n];
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		for(int i=0;i<n;i++) {
			int min=a[i];
			int j=i-1;
			while(j>=0 && a[j] > min ) {
				a[j+1]=a[j];
				j--;
			}
			a[j+1]=min;
			System.out.print("Buoc "+(i)+": ");
			for(int x=0;x<=i;x++) {
				System.out.print(a[x]+" ");
			}
			System.out.println();
		}
		
		sc.close();
	}
}
