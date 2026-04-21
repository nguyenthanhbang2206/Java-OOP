package core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


public class DanhSachThucTap1 {
	private static class SV implements Comparable<SV>{
		private int stt;
		private String ma,ten,lop,mail,dn;
		@Override
		public int compareTo(SV o) {
			return this.ten.compareTo(o.ten);
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		sc.nextLine();
		List<SV> list=new ArrayList<>();
		for(int i=1;i<=t;i++) {
			SV sv=new SV();
			sv.stt=i;
			sv.ma=sc.nextLine().trim();
			sv.ten=sc.nextLine().trim();
			sv.lop=sc.nextLine().trim();
			sv.mail=sc.nextLine().trim();
			sv.dn=sc.nextLine().trim();
			list.add(sv);
		}
		Collections.sort(list);
		int q=sc.nextInt();
		sc.nextLine();
		while(q-->0) {
			String s=sc.nextLine();
			for(SV i:list) {
				if(i.dn.equals(s)) {
					System.out.println(i.stt+" "+i.ma+" "+i.ten+" "+i.lop+" "+i.mail+" "+i.dn);
				}
			}
		}
		
		
		sc.close();
	}
}

