package core;

import java.util.ArrayList;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class DanhSachMonThi {
	private static class MonThi implements Comparable<MonThi>{
		private String ma, ten, ht;

		public MonThi(String ma, String ten, String ht) {
			super();
			this.ma = ma;
			this.ten = ten;
			this.ht = ht;
		}

		@Override
		public int compareTo(MonThi o) {
			return this.ma.compareTo(o.ma);
		}
		
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(new File("MONHOC.in"));
		int t=sc.nextInt();
		List<MonThi> list = new ArrayList<>();
		sc.nextLine();
		while(t-->0) {
			MonThi monThi = new MonThi(sc.nextLine(), sc.nextLine(), sc.nextLine());
			list.add(monThi);
		}
		Collections.sort(list);
		for(MonThi monThi : list) {
			System.out.println(monThi.ma+" "+monThi.ten+" "+monThi.ht);
		}
		
		sc.close();
	}
}
