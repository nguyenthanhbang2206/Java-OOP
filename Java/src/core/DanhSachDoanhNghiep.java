package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;

public class DanhSachDoanhNghiep {
	
	private static class Dn implements Comparable<Dn>{
		private String ma, ten;
		private int sl;
		@Override
		public int compareTo(Dn o) {
			return this.ma.compareTo(o.ma);
		}
		
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc = new Scanner(new File("DN.in"));
		int n=sc.nextInt();
		Dn[] list=new Dn[n];
		for(int i=0;i<n;i++) {
			sc.nextLine();
			list[i]=new Dn();
			list[i].ma=sc.nextLine();
			list[i].ten=sc.nextLine();
			list[i].sl=sc.nextInt();
		}
		Arrays.sort(list);
		for(Dn i :list) {
			System.out.println(i.ma+" "+i.ten+" "+i.sl);
		}
		sc.close();
	}
}
