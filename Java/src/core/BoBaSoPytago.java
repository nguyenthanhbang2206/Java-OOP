package core;

import java.util.*;

public class BoBaSoPytago {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0) {
			int n=sc.nextInt();
			List<Long> list=new ArrayList<Long>();
			for(int i=1;i<=n;i++) {
				int x=sc.nextInt();
				list.add((long)x*x);
			}
			boolean ok=false;
			Collections.sort(list);
			for(int i=list.size()-1;i>=2;i--) {
				int l=0, r=i-1;
				while(l<r) {
					if(list.get(l) + list.get(r) == list.get(i)) {
						ok=true;
						break;
					}else if(list.get(l) + list.get(r) > list.get(i)) {
						r-=1;
					}else {
						l+=1;
					}
				}
			}
			if(ok) {
				System.out.println("YES");
			}else {
				System.out.println("NO");
			}
		}
		sc.close();
	}
}
