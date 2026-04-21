package core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


public class DanhSachDoanhNghiepNhanSinhVienThucTap1 {
	private static class DN implements Comparable<DN>{
		private String ma,ten;
		private int sl;
		@Override
		public int compareTo(DN o) {
			if(this.sl != o.sl) {
				return o.sl-this.sl;
			}else {
				return this.ma.compareTo(o.ma);
			}
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		
		List<DN> list=new ArrayList<>();
		while(t-->0) {
			sc.nextLine();
			DN dn=new DN();
			dn.ma=sc.nextLine();
			dn.ten=sc.nextLine();
			dn.sl=sc.nextInt();
			list.add(dn);
		}
		Collections.sort(list);
		for(DN dn:list) {
			System.out.println(dn.ma+" "+dn.ten+" "+dn.sl);
		}
		sc.close();
	}
}
