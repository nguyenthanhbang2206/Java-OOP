package core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


public class SapXepDanhSachMatHang {
	private static class Mh implements Comparable<Mh>{
		private String ten,nhom;
		private double mua,ban;
		private int stt;
		private double ln;
		@Override
		public int compareTo(Mh o) {
			return Double.compare(o.ln, this.ln);
		}
		@Override
		public String toString() {
			return String.format("%d %s %s %.2f", stt,ten,nhom,ln);
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n=sc.nextInt();
		List<Mh> list=new ArrayList<>();
		for(int i=1;i<=n;i++) {
			Mh mh=new Mh();
			mh.stt=i;
			sc.nextLine();
			mh.ten=sc.nextLine();
			mh.nhom=sc.nextLine();
			mh.mua=sc.nextDouble();
			mh.ban=sc.nextDouble();
			mh.ln=mh.ban-mh.mua;
			list.add(mh);
		}
		Collections.sort(list);
		for(Mh i :list) {
			System.out.println(i);
		}
		sc.close();
	}
}

