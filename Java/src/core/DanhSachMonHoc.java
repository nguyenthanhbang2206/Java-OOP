package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;

public class DanhSachMonHoc {
	private static class Mh implements Comparable<Mh>{
		private String ma, ten;
		private int sl;
		@Override
		public int compareTo(Mh o) {
			return this.ten.compareTo(o.ten);
		}
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(new File("MONHOC.in"));
		int n=sc.nextInt();
		Mh[] list=new Mh[n];
		for(int i=0;i<n;i++) {
			sc.nextLine();
			list[i] = new Mh();
			list[i].ma = sc.nextLine();
			list[i].ten=sc.nextLine();
			list[i].sl=sc.nextInt();
		}
		Arrays.sort(list);
		for(Mh i :list) {
			System.out.println(i.ma+" "+i.ten+" "+i.sl);
		}
		sc.close();
	}
}
