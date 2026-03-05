package core;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class SapXepDanhSachGiangVien {
	private static class GV implements Comparable<GV>{
		private String ma,ten,mon,vt;

		@Override
		public int compareTo(GV o) {
			String[] a=this.ten.split("\\s+");
			String[] b=o.ten.split("\\s+");
			if(!a[a.length-1].equals(b[b.length-1])) {
				return a[a.length-1].compareTo(b[b.length-1]);
			}
			else {
				return this.ma.compareTo(o.ma);
			}
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		sc.nextLine();
		List<GV> list=new ArrayList<>();
		for(int i=0;i<t;i++) {
			GV gv=new GV();
			gv.ma=String.format("GV%02d", (i+1));
			gv.ten=sc.nextLine();
			gv.mon=sc.nextLine();
			String a[]=gv.mon.split("\\s+");
			String tmp="";
			for(String item:a) {
				tmp+=item.substring(0,1).toUpperCase();
			}
			gv.vt=tmp;
			list.add(gv);
		}
		int q=sc.nextInt();
		sc.nextLine();
		
		while(q-->0) {
			String s=sc.nextLine();
			
			System.out.println("DANH SACH GIANG VIEN THEO TU KHOA  "+s+":");
			for(GV i:list) {
				String ten=i.ten.toLowerCase();
				s=s.toLowerCase();
				if(ten.contains(s)) {
					System.out.println(i.ma+" "+i.ten+" "+i.vt);
				}
				
			}
		}
		
		
		sc.close();
	}
}

