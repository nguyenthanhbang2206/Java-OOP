package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.*;

public class XetTuyen {
	private static class Ts{
		private String ten, ns,ma,loai;
		private double lt,th, thuong;
		private int tuoi,tb;
		@Override
		public String toString() {
			return String.format("%s %s %d %d %s", ma,ten,tuoi,tb,loai);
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
	public static void main(String[] args) throws FileNotFoundException, ParseException {
		Scanner sc=new Scanner(new File("XETTUYEN.in"));
		int n=sc.nextInt();
		List<Ts> list=new ArrayList<>();
		for(int i=0;i<n;i++) {
			Ts ts = new Ts();
			sc.nextLine();
			ts.ma=String.format("PH%02d", (i+1));
			ts.ten=chuanHoa(sc.nextLine().trim());
			ts.ns=sc.nextLine();
			ts.lt=sc.nextDouble();
			ts.th=sc.nextDouble();
			SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
			int t=Integer.parseInt(ts.ns.substring(ts.ns.length()-4));
			ts.tuoi=2021-t;
			if(ts.lt >= 8 &&ts.th>=8) {
				ts.thuong=1.0;
			}else if(ts.lt>=7.5 &&ts.th>=7.5) {
				ts.thuong=0.5;
			}else {
				ts.thuong=0.0;
			}
			ts.tb=(int) Math.round((ts.lt+ts.th)/2.0+ts.thuong);
			if(ts.tb>10) {
				ts.tb=10;
			}
			if(ts.tb>=9) {
				ts.loai="Xuat sac";
			}else if(ts.tb==8) {
				ts.loai="Gioi";
			}else if(ts.tb==7) {
				ts.loai="Kha";
			}else if(ts.tb>=5) {
				ts.loai="Trung binh";
			}else {
				ts.loai="Truot";
			}
			list.add(ts);
		}
		for(Ts ts:list) {
			System.out.println(ts);
		}
		
		sc.close();
	}
}
