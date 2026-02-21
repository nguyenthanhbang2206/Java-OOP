package core;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class LopIntSet {
	private static class IntSet {
		private int[] a;

		public IntSet(int[] a) {
			super();
			this.a = a;
		}
		public IntSet union(IntSet s2) {
			Set<Integer> set=new TreeSet<Integer>();
			for(int x : this.a) {
				set.add(x);
			}
			for(int x : s2.a) {
				set.add(x);
			}
			List<Integer> list = new ArrayList<Integer>();
			for(int x: set) {
				list.add(x);
			}
			
			return new IntSet(list.stream().mapToInt(i -> i.intValue()).toArray());
			
		}
		@Override
		public String toString() {
			String s="";
			for(int x: this.a) {
				s=s+x+" ";
			}
			return s;
		}
	}
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
	        int n = sc.nextInt(), m = sc.nextInt(), a[] = new int[n], b[] = new int[m];
	        for(int i = 0; i<n; i++) a[i] = sc.nextInt();
	        for(int i = 0; i<m; i++) b[i] = sc.nextInt();
	        IntSet s1 = new IntSet(a);
	        IntSet s2 = new IntSet(b);
	        IntSet s3 = s1.union(s2);
	        System.out.println(s3);
		 sc.close();
	}
}
