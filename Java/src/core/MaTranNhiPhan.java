package core;

import java.util.Scanner;

public class MaTranNhiPhan {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int dem=0;
		for(int i=0;i<n;i++) {
			int x=0,y=0;
			for(int j=0;j<3;j++) {
				int tmp=sc.nextInt();
				if(tmp==1) {
					x++;
				}else {
					y++;
				}
			}
			if(x>y) {
				dem++;
			}
		}
		System.out.println(dem);
		sc.close();
	}
}
