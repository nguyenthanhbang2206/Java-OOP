package core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


public class BangDiemThanhPhan1 {
	private static class SV implements Comparable<SV>{
		private String ma,ten,lop;
		private double m1,m2,m3;
		@Override
		public int compareTo(SV o) {
			return this.ma.compareTo(o.ma);
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		
		List<SV> list=new ArrayList<>();
		for(int i=1;i<=t;i++) {
			SV sv=new SV();
			sc.nextLine();
			sv.ma=sc.nextLine();
			sv.ten=sc.nextLine();
			sv.lop=sc.nextLine();
			sv.m1=sc.nextDouble();
			sv.m2=sc.nextDouble();
			sv.m3=sc.nextDouble();
			list.add(sv);
		}
		Collections.sort(list);
		int cnt=1;
		for(SV i:list) {
			System.out.print(cnt+" ");
			System.out.println(i.ma+" "+i.ten+" "+i.lop+" "+i.m1+" "+i.m2+" "+i.m3);
			cnt++;
		}
		sc.close();
	}
}

