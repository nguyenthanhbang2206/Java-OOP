package core;

import java.util.ArrayList;
import java.util.*;

public class SapXepBangTinhTienDien {
	private static class Kh implements Comparable<Kh>{
		private String loai,ma;
		private int hs;
		private long c, m, thanhTien, pt, tongTien;
		public Kh(String loai, long c, long m) {
			super();
			this.loai = loai;
			this.c = c;
			this.m = m;
			
		}
		@Override
		public int compareTo(Kh o) {
			return Long.compare(o.tongTien, this.tongTien);
		}
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		List<Kh> list=new ArrayList<>();
		for(int i=0;i<n;i++) {
			Kh x=new Kh(sc.next(), sc.nextLong(),sc.nextLong());
			x.ma=String.format("%s%02d", "KH", (i+1));
			if(x.loai.equals("KD")) {
				x.hs=3;
			}else if(x.loai.equals("NN")) {
				x.hs=5;
			}else if(x.loai.equals("TT")) {
				x.hs=4;
			}else if(x.loai.equals("CN")) {
				x.hs=2;
			}
			
			x.thanhTien = (x.m-x.c) *x.hs*550;
			
			if(x.m-x.c <50) {
				x.pt=0;
			}else if(x.m-x.c<=100) {
				x.pt=Math.round((double)(x.thanhTien*0.35f));
			}
			else {
				x.pt=x.thanhTien;
			}
			x.tongTien=x.pt+x.thanhTien;
			list.add(x);
		}
		Collections.sort(list);
		for(Kh i:list) {
			System.out.println(i.ma+" "+i.hs+" "+i.thanhTien+" "+i.pt+" "+i.tongTien);
		}
		
		sc.close();
	}
}
