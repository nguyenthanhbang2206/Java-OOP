package core;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.*;


public class TinhTienDien {
	private static class KH{
		private String loai, ma;
		private int m,c;
		private long thanhTien,pt,sum;
		private int hs;
		
		@Override
		public String toString() {
			return String.format("%s %d %d %d %d", ma,hs, thanhTien,pt,sum);
		}
	}
	
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		List<KH> list=new ArrayList<>();
		for(int i=0;i<n;i++) {
			KH kh=new KH();
			kh.loai=sc.next();
			kh.c=sc.nextInt();
			kh.m=sc.nextInt();
			kh.ma=String.format("KH%02d", (i+1));
			if(kh.loai.equals("KD")) {
				kh.hs=3;
			}else if(kh.loai.equals("NN")) {
				kh.hs=5;
			}else if(kh.loai.equals("TT")){
				kh.hs=4;
			}else {
				kh.hs=2;
			}
			kh.thanhTien=(kh.m-kh.c)*kh.hs*550;
			if(kh.m-kh.c >100) {
				kh.pt=kh.thanhTien;
			}else if(kh.m-kh.c>=50){
				kh.pt=(long)Math.round(0.35f*kh.thanhTien);
			}else {
				kh.pt=0;
			}
			kh.sum=kh.pt+kh.thanhTien;
			list.add(kh);
		}
		for(KH i:list) {
			System.out.println(i);
		}
		sc.close();
	}
}

