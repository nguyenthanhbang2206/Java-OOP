package core;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.*;
import java.util.Scanner;

public class BienDoiST {
	private static class Pair{
		int first,second;

		public Pair(int first, int second) {
			super();
			this.first = first;
			this.second = second;
		}
		
	}
	public static int solve(int s,int t) {
		Queue<Pair> queue=new LinkedList<BienDoiST.Pair>();
		queue.add(new Pair(s, 0));
		Set<Integer> set=new HashSet<>();
		set.add(s);
		while(!queue.isEmpty()) {
			Pair top = queue.poll();
			int gt=top.first;
			int dem=top.second;
			
			if(gt == t) {
				return dem;
			}
			if(gt-1>0 && !set.contains(gt-1)) {
				queue.add(new Pair(gt-1,dem+1));
				set.add(gt-1);
			}
			if(gt<Math.max(s, t) &&!set.contains(gt*2)) {
				queue.add(new Pair(gt*2,dem+1));
				set.add(gt*2);
			}
			
		}
		return -1;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			int s=sc.nextInt();
			int t=sc.nextInt();
			System.out.println(solve(s,t));
		}
		sc.close();
	}
}
