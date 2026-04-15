package core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


public class BangDiemHocSinh {
	private static class Hs implements Comparable<Hs>{
		private String name,ma;
		private double tb;
		private String loai;
		private List<Double> diem=new ArrayList<Double>();
		@Override
		public int compareTo(Hs o) {
			if(this.tb != o.tb) {
				return Double.compare(o.tb, this.tb);
			}else {
				return this.ma.compareTo(o.ma);
			}
		}
		@Override
		public String toString() {
			return String.format("%s %s %.1f %s", ma,name,tb,loai);
		}
		
		
	}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
		List<Hs> list=new ArrayList<>();
		for(int i=0;i<n;i++) {
			
			Hs hs=new Hs();
			sc.nextLine();
			hs.ma=String.format("HS%02d", (i+1));
			hs.name=sc.nextLine();
			List<Double> diem=new ArrayList<Double>();
			double tb=0.0;
			for(int j=1;j<=10;j++) {
				double x=sc.nextDouble();
				if(j==1||j==2) {
					tb+=x*2.0;
				}else {
					tb+=x;
				}
				diem.add(x);
			}
			hs.diem=diem;
			hs.tb=tb/12.0;
			hs.tb=Math.round(hs.tb*10.0);
			hs.tb/=10.0;
			if(hs.tb>=9.0) {
				hs.loai="XUAT SAC";
			}else if(hs.tb >=8) {
				hs.loai="GIOI";
			}else if(hs.tb>=7) {
				hs.loai="KHA";
			}else if(hs.tb >= 5) {
				hs.loai="TB";
			}else {
				hs.loai="YEU";
			}
			list.add(hs);
		}
		Collections.sort(list);
		for(Hs i:list) {
			System.out.println(i);
		}
		sc.close();
	}
}

