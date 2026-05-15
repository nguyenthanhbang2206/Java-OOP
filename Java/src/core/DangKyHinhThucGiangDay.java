package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class DangKyHinhThucGiangDay {
	private static class Mh implements Comparable<Mh>{
		private String ma,ten,lt,th;
		private int tc;
		@Override
		public int compareTo(Mh o) {
			return this.ma.compareTo(o.ma);
		}
		@Override
		public String toString() {
			return String.format("%s %s %d %s %s", ma,ten,tc,lt,th);
		}
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(new File("MONHOC.in"));
		int t=sc.nextInt();
		sc.nextLine();
		List<Mh> list=new ArrayList<>();
		while(t-->0) {
			Mh mh=new Mh();
			mh.ma=sc.nextLine();
			mh.ten=sc.nextLine();
			mh.tc=sc.nextInt();
			sc.nextLine();
			mh.lt=sc.nextLine();
			mh.th=sc.nextLine();
			if(mh.th.equals("Truc tuyen") || mh.th.endsWith(".ptit.edu.vn")) {
				list.add(mh);
			}
		}
		Collections.sort(list);
		for(Mh i:list) {
			System.out.println(i);
		}
		
		sc.close();
	}
}
