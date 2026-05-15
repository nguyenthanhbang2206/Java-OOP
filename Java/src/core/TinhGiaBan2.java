package core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


public class TinhGiaBan2 {
	private static class Mh implements Comparable<Mh>{
		private String ten, dv,ma;
		private long gia, sl, phiVc, thanhTien, giaBan;
		public Mh(String ten, String dv, long gia, long sl) {
			super();
			this.ten = ten;
			this.dv = dv;
			this.gia = gia;
			this.sl = sl;
			
		}
		@Override
		public String toString() {
			return String.format("%s %s %s %d %d %d", ma,ten,dv,phiVc,thanhTien,giaBan);
		}
		@Override
		public int compareTo(Mh o) {
			return Long.compare(o.giaBan, this.giaBan);
		}
		
		
	}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
		List<Mh> list=new ArrayList<>();
		for(int i=0;i<n;i++) {
			
			Mh mh=new Mh(sc.next(),sc.next(),sc.nextLong(),sc.nextLong());
			mh.ma=String.format("MH%02d", (i+1));
			mh.phiVc=Math.round((mh.gia*mh.sl)*0.05);
			mh.thanhTien=Math.round(mh.gia*mh.sl+mh.phiVc);
			mh.giaBan=(long) (Math.ceil((mh.thanhTien+0.02*mh.thanhTien)/mh.sl/100.0));
			mh.giaBan*=100;
			list.add(mh);
			
		}
		Collections.sort(list);
		for(Mh i:list) {
			System.out.println(i);
		}
		sc.close();
	}
}


