package core;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Scanner;

public class DanhSachSinhVienTrongFile2 {
	private static class Sv implements Comparable<Sv>{
		private String ma,ten,lop,ns;
		private double gpa;

		@Override
		public int compareTo(Sv o) {
			return this.ma.compareTo(o.ma);
		}
	}
	public static void main(String[] args) throws Exception {
		Scanner sc=new Scanner(new File("SV.in"));
		int n=sc.nextInt();
		Sv[] list=new Sv[n];
		for(int i=0;i<n;i++) {
			list[i]=new Sv();
			sc.nextLine();
			list[i].ma=String.format("B20DCCN%03d", (i+1));
			String ten=sc.nextLine().trim();
			list[i].lop=sc.nextLine().trim();
			list[i].ns=sc.nextLine().trim();
			String[] a = ten.split("\\s+");
			String res="";
			for(int j=0;j<a.length;j++) {
				a[j] = a[j].substring(0,1).toUpperCase() + a[j].substring(1).toLowerCase();
				res+=a[j]+" ";
			}
			list[i].ten=res.trim();
			SimpleDateFormat sdf= new SimpleDateFormat("dd/MM/yyyy");
			Date d=sdf.parse(list[i].ns);
			list[i].ns=new SimpleDateFormat("dd/MM/yyyy").format(d);
			list[i].gpa=sc.nextDouble();
		}
		Arrays.sort(list);
		for(Sv i:list) {
			System.out.printf("%s %s %s %s %.2f\n", i.ma,i.ten,i.lop,i.ns,i.gpa);
		}
		sc.close();
	}
}
