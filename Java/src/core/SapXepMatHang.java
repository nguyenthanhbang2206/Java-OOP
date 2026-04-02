package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.Scanner;

public class SapXepMatHang {
	private static class Mh implements Comparable<Mh>{
		private String ma,ten,nhom;
		private double mua, ban, ln;
		@Override
		public int compareTo(Mh o) {
			return (int)(o.ln - this.ln);
		}
		@Override
		public String toString() {
			return String.format("%s %s %s %.2f", ma,ten,nhom,ln);
		}
		
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc = new Scanner(new File("MATHANG.in"));
		int n=sc.nextInt();
		Mh[] list=new Mh[n];
		for(int i=0;i<n;i++) {
			sc.nextLine();
			list[i]=new Mh();
			list[i].ten = sc.nextLine();
			list[i].nhom=sc.nextLine();
			list[i].mua=sc.nextDouble();
			list[i].ban=sc.nextDouble();
			if(i+1<10) {
				list[i].ma="MH0"+(i+1);
			}
			else {
				list[i].ma="MH"+(i+1);
			}
			list[i].ln = list[i].ban-list[i].mua;
		}
		Arrays.sort(list);
		for(Mh i :list) {
			System.out.println(i);
		}
		
		sc.close();
	}
}
