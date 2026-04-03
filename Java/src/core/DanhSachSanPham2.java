package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class DanhSachSanPham2 {
	private static class Sp implements Comparable<Sp>{
		private String ma, ten;
		private int gia, tg;
		public String getMa() {
			return ma;
		}
		public void setMa(String ma) {
			this.ma = ma;
		}
		public String getTen() {
			return ten;
		}
		public void setTen(String ten) {
			this.ten = ten;
		}
		public int getGia() {
			return gia;
		}
		public void setGia(int gia) {
			this.gia = gia;
		}
		public int getTg() {
			return tg;
		}
		public void setTg(int tg) {
			this.tg = tg;
		}
		@Override
		public int compareTo(Sp o) {
			if(o.gia != this.gia) {
				return o.gia - this.gia;
			}
			return this.ma.compareTo(o.ma);
		}
		@Override
		public String toString() {
			return ma + " "+ten+" "+gia+" "+tg;
		}
		
		
	}

	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc = new Scanner(new File("SANPHAM.in"));
		int n=sc.nextInt();
		ArrayList<Sp> list=new ArrayList<>();
		for(int i=0;i<n;i++) {
			sc.nextLine();
			Sp x = new Sp();
			x.setMa(sc.nextLine());
			x.setTen(sc.nextLine());
			x.setGia(sc.nextInt());
			x.setTg(sc.nextInt());
			list.add(x);
		}
		Collections.sort(list);
		
		for(Sp i:list) {
			System.out.println(i);
		}
		sc.close();
	}
}
