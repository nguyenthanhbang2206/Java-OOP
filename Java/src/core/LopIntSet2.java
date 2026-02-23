package core;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.io.File;
import java.io.IOException;
import java.util.*;


public class LopIntSet2 {
	private static class IntSet {
		private int[] a;

		public IntSet(int[] a) {
			super();
			this.a = a;
		}
		public IntSet intersection(IntSet s2) {
			Set<Integer> set=new TreeSet<Integer>();
			for(int x : this.a) {
				set.add(x);
			}
			Set<Integer> set2=new TreeSet<Integer>();
			for(int x : s2.a) {
				if(set.contains(x)) {
					set2.add(x);
				}
			}
			List<Integer> list = new ArrayList<Integer>();
			for(int x: set2) {
				list.add(x);
			}
			
			return new IntSet(list.stream().mapToInt(x->x).toArray());
			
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
	public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(new File("DATA.in"));
        int n = sc.nextInt(), m = sc.nextInt(), a[] = new int[n], b[] = new int[m];
        for(int i = 0; i<n; i++) a[i] = sc.nextInt();
        for(int i = 0; i<m; i++) b[i] = sc.nextInt();
        IntSet s1 = new IntSet(a);
        IntSet s2 = new IntSet(b);
        IntSet s3 = s1.intersection(s2);
        System.out.println(s3);
        sc.close();
    }
}
