package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


public class DanhSachCaThi {
	private static class Ct implements Comparable<Ct>{
		private String ma, ngay, gio,phong;
		
		public Ct(String ma, String ngay, String gio, String phong) {
			super();
			this.ma = ma;
			this.ngay = ngay;
			this.gio = gio;
			this.phong = phong;
		}

		@Override
		public String toString() {
			return String.format("%s %s %s %s", ma,ngay,gio,phong);
		}

		@Override
		public int compareTo(Ct o) {
			int nam1=Integer.parseInt(this.ngay.substring(6));
			int nam2=Integer.parseInt(o.ngay.substring(6));
			int m1=Integer.parseInt(this.ngay.substring(3,5));
			int m2=Integer.parseInt(o.ngay.substring(3,5));
			int d1=Integer.parseInt(this.ngay.substring(0,2));
			int d2=Integer.parseInt(o.ngay.substring(0,2));
			
			int h1=Integer.parseInt(this.gio.substring(0,2));
			int h2=Integer.parseInt(o.gio.substring(0,2));
			int mm1=Integer.parseInt(this.gio.substring(3));
			int mm2=Integer.parseInt(o.gio.substring(3));
			if(nam1!=nam2) {
				return nam1-nam2;
			}else if(m1!=m2) {
				return m1-m2;
			}else if(d1!=d2) {
				return d1-d2;
			}else if(h1!=h2) {
				return h1-h2;
			}else if(mm1!=mm2) {
				return mm1-mm2;
			}else {
				return this.ma.compareTo(o.ma);
			}
		}
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc= new Scanner(new File("CATHI.in"));
		int n=sc.nextInt();
		List<Ct> list=new ArrayList<>();
		for(int i=0;i<n;i++) {
			list.add(new Ct(String.format("C%03d", (i+1)),sc.next(),sc.next(),sc.next()));
		}
		Collections.sort(list);
		for(Ct i:list) {
			System.out.println(i);
		}
		sc.close();
	}
}

