package core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


public class BangTheoDoiNhapXuatHang {
	private static class Hh implements Comparable<Hh>{
		private String ma;
		private int sln, slx;
		private long gia,tien,thue;
		@Override
		public String toString() {
			return String.format("%s %d %d %d %d %d", ma, sln,slx,gia,tien,thue);
		}
		@Override
		public int compareTo(Hh o) {
			return (int) (o.thue-this.thue);
		}
	}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
		List<Hh> list=new ArrayList<>();
		
		for(int i=0;i<n;i++) {
			Hh hh=new Hh();
			hh.ma=sc.next();
			hh.sln=sc.nextInt();
			if(hh.ma.charAt(0) == 'A') {
				hh.slx=(int) Math.round(0.6*hh.sln);
			}else {
				hh.slx=(int) Math.round(0.7*hh.sln);
			}
			if(hh.ma.charAt(hh.ma.length()-1) == 'Y') {
				hh.gia=110000;
			}else {
				hh.gia=135000;
			}
			hh.tien=hh.slx*hh.gia;
			if(hh.ma.charAt(0) == 'A' &&hh.ma.charAt(hh.ma.length()-1) == 'Y' ) {
				hh.thue=Math.round(hh.tien*0.08);
			}else if(hh.ma.charAt(0) == 'A' &&hh.ma.charAt(hh.ma.length()-1) == 'N' ) {
				hh.thue=Math.round(hh.tien*0.11);
			}else if(hh.ma.charAt(0) == 'B' &&hh.ma.charAt(hh.ma.length()-1) == 'Y' ) {
				hh.thue=Math.round(hh.tien*0.17);
			}else if(hh.ma.charAt(0) == 'B' &&hh.ma.charAt(hh.ma.length()-1) == 'N' ) {
				hh.thue=Math.round(hh.tien*0.22);
			}
			list.add(hh);
			
		}
		char x=sc.next().charAt(0);
		Collections.sort(list);
		for(Hh i:list) {
			if(i.ma.charAt(0)==x) {
				System.out.println(i);
			}
		}
		sc.close();
	}
}
