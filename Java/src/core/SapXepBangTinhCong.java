package core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


public class SapXepBangTinhCong   {
	
	private static class Nv implements Comparable<Nv>{
		private String ma, ten;
		private long luong, thuong, pc,thucLinh;
		
		@Override
		public String toString() {
			return String.format("%s %s %d %d %d %d", ma, ten, luong, thuong, pc, thucLinh);
		}

		@Override
		public int compareTo(Nv o) {
			return (int) (o.thucLinh - this.thucLinh);
		}
	}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
		sc.nextLine();
		List<Nv> list=new ArrayList<>();
		for(int i=0;i<n;i++) {
			String ten=sc.nextLine();
			long ln=sc.nextLong();
			int sn=sc.nextInt();
			sc.nextLine();
			String cv=sc.nextLine();
			Nv nv=new Nv();
			nv.ten=ten;
			nv.luong = (long) ln*sn;
			nv.ma=String.format("NV%02d", (i+1));
			if(sn >= 25) {
				nv.thuong = (long) (0.2*nv.luong);
			}else if(sn>=22) {
				nv.thuong = (long) (0.1*nv.luong);
			}else {
				nv.thuong = 0;
			}
			if(cv.equals("GD")) {
				nv.pc=250000;
			}else if(cv.equals("PGD")) {
				nv.pc=200000;
			}else if(cv.equals("TP")) {
				nv.pc=180000;
			}else {
				nv.pc=150000;
			}
			nv.thucLinh=nv.luong + nv.thuong+nv.pc;
			list.add(nv);
			
		}
		Collections.sort(list);
		for(Nv i:list) {
			System.out.println(i);
		}
		
		sc.close();
	}
}


