package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Scanner;

public class TinhTienPhong {
	private static class Kh implements Comparable<Kh>{
		private String ma,ten, phong, den, di;
		private int ps, soNgay;
		private long sum;
		public int dem() {
			int f=den.indexOf("/");
			int l=den.lastIndexOf("/");
			int f2=di.indexOf("/");
			int l2=di.lastIndexOf("/");
			
			LocalDate x=LocalDate.of(Integer.parseInt(den.substring(l+1)), Integer.parseInt(den.substring(f+1, l)), Integer.parseInt(den.substring(0, f)));
			LocalDate y=LocalDate.of(Integer.parseInt(di.substring(l2+1)), Integer.parseInt(di.substring(f2+1, l2)), Integer.parseInt(di.substring(0, f2)));
			return (int)ChronoUnit.DAYS.between(x, y)+1;
		}
		public long tong() {
			char t=phong.charAt(0);
			int gia = 0;
			if(t=='1') {
				gia = 25;
			}else if(t=='2') {
				gia=34;
			}else if(t=='3') {
				gia=50;
			}else if(t=='4') {
				gia=80;
			}
			return (long)(this.soNgay * gia) + ps;
		}
		@Override
		public int compareTo(Kh o) {
			return (int) (o.sum - this.sum);
		}
	}
	public static String chuanHoa(String s) {
		String[] a=s.split("\\s+");
		String res="";
		for(int i=0;i<a.length;i++) {
			StringBuilder sb=new StringBuilder(a[i]);
			res+=sb.substring(0,1).toUpperCase()+sb.substring(1).toLowerCase()+" ";
		}
		return res.trim();
	}
	
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(new File("KHACHHANG.in"));
		int n=Integer.parseInt(sc.nextLine());
		Kh[] list=new Kh[n];
		for(int i=0;i<n;i++) {
			list[i]=new Kh();
			list[i].ten=chuanHoa(sc.nextLine().trim());
			list[i].phong=sc.nextLine().trim();
			list[i].den=sc.nextLine().trim();
			list[i].di=sc.nextLine().trim();
			list[i].ps=Integer.parseInt(sc.nextLine().trim());
			list[i].soNgay = list[i].dem();
			list[i].sum = list[i].tong();
			if(i+1<10) {
				list[i].ma = "KH0" +(i+1);
			}else {
				list[i].ma="KH" +(i+1);
			}
		}
		Arrays.sort(list);
		for(Kh i:list) {
			System.out.println(i.ma+" "+i.ten+" "+i.phong+" "+i.soNgay+" "+i.sum);
		}
		sc.close();
	}
}