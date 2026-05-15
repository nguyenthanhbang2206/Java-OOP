package core;

import java.util.ArrayList;
import java.util.List;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;


public class XepLoai {
	private static class SV implements Comparable<SV>{
		private String ten,loai,ma;
		private int lt,th,thi;
		private double tb;
		@Override
		public int compareTo(SV o) {
			return Double.compare(o.tb, this.tb);
		}
		@Override
		public String toString() {
			return String.format("%s %s %.2f %s", ma,ten,tb,loai);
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
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(new File("BANGDIEM.in"));
		int n=sc.nextInt();
		List<SV> list=new ArrayList<>();
		for(int i=0;i<n;i++) {
			SV sv=new SV();
			sc.nextLine();
			sv.ten=chuanHoa(sc.nextLine().trim());
			sv.lt=sc.nextInt();
			sv.th=sc.nextInt();
			sv.ma=String.format("SV%02d",(i+1));
			sv.thi=sc.nextInt();
			sv.tb=(0.25*sv.lt + 0.35*sv.th+0.4*sv.thi);
			if(sv.tb >=8) {
				sv.loai="GIOI";
			}else if(sv.tb>=6.5) {
				sv.loai="KHA";
			}else if(sv.tb>5) {
				sv.loai="TRUNG BINH";
			}else {
				sv.loai="KEM";
			}
			list.add(sv);
		}
		Collections.sort(list);
		for(SV i:list) {
			System.out.println(i);
		}
		sc.close();
	}
}

