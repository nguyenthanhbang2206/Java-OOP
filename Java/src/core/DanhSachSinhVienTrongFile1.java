package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;

public class DanhSachSinhVienTrongFile1 {
	private static class Sv implements Comparable<Sv>{
		private String ma,ten,lop,email;

		@Override
		public int compareTo(Sv o) {
			return this.ma.compareTo(o.ma);
		}
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(new File("SINHVIEN.in"));
		int n=sc.nextInt();
		Sv[] list=new Sv[n];
		sc.nextLine();
		for(int i=0;i<n;i++) {
			list[i]=new Sv();
			list[i].ma=sc.nextLine().trim();
			String ten=sc.nextLine().trim();
			list[i].lop=sc.nextLine().trim();
			list[i].email=sc.nextLine().trim();
			String[] a = ten.split("\\s+");
			String res="";
			for(int j=0;j<a.length;j++) {
				a[j] = a[j].substring(0,1).toUpperCase() + a[j].substring(1).toLowerCase();
				res+=a[j]+" ";
			}
			list[i].ten=res;
		}
		Arrays.sort(list);
		for(int i=0;i<n;i++) {
			System.out.println(list[i].ma+" "+list[i].ten+list[i].lop+" "+list[i].email);
		}
		sc.close();
	}
}
