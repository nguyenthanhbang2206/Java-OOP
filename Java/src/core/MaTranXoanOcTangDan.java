package core;

import java.util.*;

public class MaTranXoanOcTangDan {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		List<Integer> list=new ArrayList<Integer>();
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=n;j++) {
				list.add(sc.nextInt());
			}
		}
		Collections.sort(list);
		int[][] a=new int[n][n];
		int cnt=0;
		int c1=0,c2=n-1,h1=0,h2=n-1;
		while(c1<=c2 && h1<=h2) {
			for(int i=c1;i<=c2;i++) {
				a[h1][i]=list.get(cnt);
				cnt++;
			}
			h1++;
			if(h1>h2) {
				break;
			}
			for(int i=h1;i<=h2;i++) {
				a[i][c2]=list.get(cnt);
				cnt++;
			}
			c2--;
			if(c1>c2) {
				break;
			}
			for(int i=c2;i>=c1;i--) {
				a[h2][i]=list.get(cnt);cnt++;
			}
			h2--;
			if(h1>h2) {
				break;
			}
			for(int i=h2;i>=h1;i--) {
				a[i][c1]=list.get(cnt);cnt++;
			}
			c1++;
			if(c1>c2) {
				break;
			}
		}
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
		sc.close();
	}
}
