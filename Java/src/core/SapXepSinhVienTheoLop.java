package core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


public class SapXepSinhVienTheoLop {
	private static class Sv implements Comparable<Sv>{
		private String ma,ten,lop,mail;

		public Sv(String ma, String ten, String lop, String mail) {
			super();
			this.ma = ma;
			this.ten = ten;
			this.lop = lop;
			this.mail = mail;
		}

		@Override
		public int compareTo(Sv o) {
			if(!this.lop.equals(o.lop)) {
				return this.lop.compareTo(o.lop);
			}else {
				return this.ma.compareTo(o.ma);
			}
			
		}
		
	}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
		sc.nextLine();
		List<Sv> list=new ArrayList<>();
		for(int i=0;i<n;i++) {
			list.add(new Sv(sc.nextLine(),sc.nextLine(),sc.nextLine(),sc.nextLine()));
		}
		Collections.sort(list);
		for(Sv i:list) {
			System.out.println(i.ma+" "+i.ten+" "+i.lop+" "+i.mail);
		}
		sc.close();
	}
}
