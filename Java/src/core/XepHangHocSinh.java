package core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;


public class XepHangHocSinh {
	private static class SV{
		private String ma,ten,loai;
		private int rank,stt;
		private double dtb;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		List<SV> list=new ArrayList<>();
		for(int i=1;i<=t;i++) {
			SV sv=new SV();
			sc.nextLine();
			sv.ten=sc.nextLine();
			sv.dtb=sc.nextDouble();
			if(sv.dtb>=9) {
				sv.loai="Gioi";
			}else if(sv.dtb>=7) {
				sv.loai="Kha";
			}else if(sv.dtb>=5) {
				sv.loai="Trung Binh";
			}else {
				sv.loai="Yeu";
			}
			sv.stt=i;
			sv.ma=String.format("HS%02d", (i));
			list.add(sv);
		}
		Collections.sort(list, new Comparator<SV>() {

			@Override
			public int compare(SV o1, SV o2) {
				return -Double.compare(o1.dtb, o2.dtb);
			}
			
		});
		int cnt=1;
		list.get(0).rank=1;
		for(int i=1;i<list.size();i++) {
			cnt++;
			if(list.get(i).dtb==list.get(i-1).dtb) {
				list.get(i).rank=list.get(i-1).rank;
			}else {
				list.get(i).rank=cnt;
			}
			
		}
		Collections.sort(list, new Comparator<SV>() {

			@Override
			public int compare(SV o1, SV o2) {
				return Integer.compare(o1.stt, o2.stt);
			}
		
		});
		for(SV i:list) {
			System.out.println(i.ma+" "+i.ten+" "+i.dtb+" "+i.loai+" "+i.rank);
		}
		
		sc.close();
	}
}
