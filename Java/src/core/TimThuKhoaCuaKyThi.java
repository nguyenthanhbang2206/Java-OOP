package core;

import java.util.ArrayList;
import java.util.*;

public class TimThuKhoaCuaKyThi {
	private static class Ts implements Comparable<Ts>{
		private String ten,ns;
		private int stt;
		private double m1,m2,m3;
		private double sum;
		@Override
		public int compareTo(Ts o) {
			if(this.sum != o.sum) {
				return Double.compare(o.sum, this.sum);
			}else {
				return this.stt-o.stt;
			}
		}
		@Override
		public String toString() {
			return String.format("%d %s %s %.1f", stt,ten,ns,sum);
		}
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		List<Ts> list=new ArrayList<>();
		double max=0;
		for(int i=1;i<=n;i++) {
			Ts ts=new Ts();
			sc.nextLine();
			ts.stt=i;
			ts.ten=sc.nextLine();
			ts.ns=sc.nextLine();
			ts.m1=sc.nextDouble();
			ts.m2=sc.nextDouble();
			ts.m3=sc.nextDouble();
			ts.sum=ts.m1+ts.m2+ts.m3;
			max=Math.max(ts.sum, max);
			list.add(ts);
		}
		Collections.sort(list);
		for(Ts i: list) {
			if(i.sum==max) {
				System.out.println(i);
			}
		}
		sc.close();
	}
}
