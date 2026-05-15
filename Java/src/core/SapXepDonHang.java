package core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


public class SapXepDonHang {
	private static class DH implements Comparable<DH>{
		private String ten,ma;
		private long gia,sl, giamGia, thanhTien;
		private String stt;
		@Override
		public int compareTo(DH o) {
			return this.stt.compareTo(o.stt);
		}
		@Override
		public String toString() {
			return String.format("%s %s %s %d %d", ten,ma,stt,giamGia, thanhTien);
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		List<DH> list=new ArrayList<>();
		for(int i=1;i<=t;i++) {
			DH dh=new DH();
			sc.nextLine();
			dh.ten=sc.nextLine();
			dh.ma=sc.nextLine();
			dh.gia=sc.nextLong();
			dh.sl=sc.nextLong();
			if(dh.ma.charAt(dh.ma.length()-1)=='1') {
				dh.giamGia=(long) (0.5*dh.gia*dh.sl);
			}else {
				dh.giamGia=(long) (0.3*dh.gia*dh.sl);
			}
			dh.stt=dh.ma.substring(1,4);
			dh.thanhTien=dh.gia*dh.sl - dh.giamGia;
			list.add(dh);
		}
		Collections.sort(list);
		for(DH i:list) {
			System.out.println(i);
		}
		sc.close();
	}
}

