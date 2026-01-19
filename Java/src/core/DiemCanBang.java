package core;

import java.util.Scanner;

public class DiemCanBang {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		
		
		while(t-->0) {
			int n=sc.nextInt();
			int[] a= new int[n];
			int[] sum=new int[n];
			for(int i=0;i<n;i++) {
				a[i]=sc.nextInt();
				if(i==0) {
					sum[0]=a[0];
				}else {
					sum[i]=sum[i-1]+a[i];
				}
				
			}
			boolean ok=false;
			for(int i=1;i<n;i++) {
				int left=sum[i]-a[i];
				int right=sum[n-1]-sum[i];
				if(left==right) {
					ok=true;
					System.out.println(i+1);
					break;
				}
			}
			if(!ok) {
				System.out.println("-1");
			}

		}
		
		
		
		sc.close();
	}
}
