package core;

import java.util.Scanner;

public class SxDoiChoTrucTiep {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] a= new int[n];
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
		}
		for(int i=0;i<n-1;i++) {
			int min=i;
			for(int j=i+1;j<n;j++) {
				if(a[j]<a[min]) {
					int tmp=a[j];
					a[j]=a[min];
					a[min]=tmp;
				}
				
			}
			
			
			System.out.print("Buoc "+(i+1)+": ");
			for(int j=0;j<n;j++) {
				System.out.print(a[j]+" ");
			}
			System.out.println();
			
		}
		
		sc.close();
	}
}

