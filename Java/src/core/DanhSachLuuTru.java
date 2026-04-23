package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Scanner;

public class DanhSachLuuTru {
	private static class KH implements Comparable<KH>{
		private String ma, ten, phong, den, di;
		private int kc;
		
		public int dem() {
			LocalDate s = LocalDate.of(Integer.parseInt(this.den.substring(7)), Integer.parseInt(this.den.substring(3, 5)), Integer.parseInt(this.den.substring(0, 2)));
			LocalDate t = LocalDate.of(Integer.parseInt(this.di.substring(7)), Integer.parseInt(this.di.substring(3, 5)), Integer.parseInt(this.di.substring(0, 2)));

			return (int)ChronoUnit.DAYS.between(s, t);
		}

		@Override
		public int compareTo(KH o) {
			return o.kc - this.kc;
		}
		
		
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc = new Scanner(new File("KHACH.in"));
		int n=sc.nextInt();
		KH[] list = new KH[n];
		sc.nextLine();
		for(int i=0;i<n;i++) {
			list[i] = new KH();
			if(i +1 < 10) {
				list[i].ma = "KH0"+(i+1);
			}else {
				list[i].ma = "KH" + (i+1);
			}
			list[i].ten = sc.nextLine();
			list[i].phong = sc.nextLine();
			list[i].den = sc.nextLine();
			list[i].di = sc.nextLine();
			list[i].kc = list[i].dem();
		}
		Arrays.sort(list);
		for(KH i : list) {
			System.out.println(i.ma+ " "+i.ten+" "+i.phong+" "+i.kc);
		}
		
		sc.close();
	}
}


