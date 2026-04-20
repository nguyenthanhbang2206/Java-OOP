package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


public class DiemTuyenSinh {
	private static class TS implements Comparable<TS>{
		private String ten,dt, tt,ma,kv;
		private double diem, sum;
		@Override
		public int compareTo(TS o) {
			if(this.sum!=o.sum) {
				return Double.compare(o.sum, this.sum);
			}else {
				return this.ma.compareTo(o.ma);
			}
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
		Scanner sc=new Scanner(new File("THISINH.in"));
		int n=sc.nextInt();
		List<TS> list=new ArrayList<>();
		sc.nextLine();
		for(int i=0;i<n;i++) {
			TS ts=new TS();
			ts.ten=chuanHoa(sc.nextLine().trim());
			ts.diem=sc.nextDouble();
			sc.nextLine();
			ts.dt=sc.nextLine().trim();
			ts.kv=sc.nextLine().trim();
			ts.sum=ts.diem;
			if(ts.kv.equals("1")) {
				ts.sum+=1.5;
			}else if(ts.kv.equals("2")) {
				ts.sum+=1.0;
			}
			if(!ts.dt.equals("Kinh")) {
				ts.sum+=1.5;
			}
			ts.ma=String.format("TS%02d", (i+1));
			if(ts.sum>=20.5) {
				ts.tt="Do";
			}else {
				ts.tt="Truot";
			}
			list.add(ts);
		}
		Collections.sort(list);
		for(TS i:list) {
			System.out.println(i.ma+" "+i.ten+" "+i.sum+" "+i.tt);
		}
		sc.close();
	}
}
