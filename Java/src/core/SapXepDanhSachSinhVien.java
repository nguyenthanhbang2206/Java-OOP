package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.*;

public class SapXepDanhSachSinhVien {
	private static class SV implements Comparable<SV>{
		private String ma,ten,dt,mail;

		@Override
		public int compareTo(SV o) {
			String[] a1=this.ten.split("\\s+");
			String[] a2=o.ten.split("\\s+");
			String s=String.join(" ", Arrays.copyOfRange(a1, 1, a1.length-1));
			String t=String.join(" ", Arrays.copyOfRange(a2, 1, a2.length-1));
			if(!a1[a1.length-1].equals(a2[a2.length-1])) {
				return a1[a1.length-1].compareTo(a2[a2.length-1]);
			}
			else if(!a1[0].equals(a2[0])) {
				return a1[0].compareTo(a2[0]);
			}else if(!t.equals(s)){
				
				return s.compareTo(t);
			}else {
				return this.ma.compareTo(o.ma);
			}
		}
		
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(new File("SINHVIEN.in"));
		int t=sc.nextInt();
		sc.nextLine();
		List<SV> list=new ArrayList<>();
		while(t-->0) {
			SV sv=new SV();
			sv.ma=sc.nextLine();
			sv.ten=sc.nextLine();
			sv.dt=sc.nextLine();
			sv.mail=sc.nextLine();
			list.add(sv);
		}
		Collections.sort(list);
		for(SV i:list) {
			System.out.println(i.ma+" "+i.ten+" "+i.dt+" "+i.mail);
		}
		
		sc.close();
	}
}
