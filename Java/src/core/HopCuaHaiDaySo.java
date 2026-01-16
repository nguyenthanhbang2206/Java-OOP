package core;

import java.util.*;

public class HopCuaHaiDaySo {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt(),m=sc.nextInt();
		int[] a=new int[n];
		int[] b=new int[m];
		Set<Integer> set = new TreeSet<Integer>();
		for(int i=0;i<n;i++) {
			a[i]=sc.nextInt();
			set.add(a[i]);
		}
		for(int i=0;i<m;i++) {
			b[i]=sc.nextInt();
			set.add(b[i]);
		}
		for(Integer x : set) {
			System.out.print(x+" ");
		}
		sc.close();
	}
}
