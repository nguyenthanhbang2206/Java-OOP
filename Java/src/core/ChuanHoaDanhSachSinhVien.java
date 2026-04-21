package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class ChuanHoaDanhSachSinhVien {
	private static class SinhVien{
		private String ma,lop,ten,ns;
		private double gpa;
		public SinhVien(int id, String ten, String lop, String ns, double gpa) throws ParseException {
			this.ma=String.format("B20DCCN%03d", id);
			this.ten=chuanHoa(ten);
			this.lop=lop;
			this.ns=chuanHoaNs(ns);
			this.gpa=gpa;
		}
		
		@Override
		public String toString() {
			return String.format("%s %s %s %s %.2f", ma,ten,lop,ns,gpa);
		}
	}
	public static String chuanHoa(String s) {
		String[] a=s.split("\\s+");
		String res="";
		for(String i:a) {
			res+=i.substring(0,1).toUpperCase()+i.substring(1).toLowerCase()+" ";
		}
		return res.trim();
	}
	public static String chuanHoaNs(String ns) throws ParseException {
		SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
		Date d=sdf.parse(ns);
		return new SimpleDateFormat("dd/MM/yyyy").format(d);
	}
	public static void main(String[] args) throws FileNotFoundException, ParseException {
		Scanner sc=new Scanner(new File("SINHVIEN.in"));
		int n=sc.nextInt();
		List<SinhVien> list=new ArrayList<>();
		for(int i=1;i<=n;i++) {
			sc.nextLine();
			list.add(new SinhVien(i,sc.nextLine().trim(),sc.nextLine().trim(),sc.nextLine().trim(),sc.nextDouble()));
		}
		for(SinhVien i:list) {
			System.out.println(i);
		}
		sc.close();
	}
}
