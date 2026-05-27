package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Scanner;


public class ThoiGianOnlineLienTuc {
	private static class SV implements Comparable<SV>{
		private String ten, vao,ra;
		private long sum;

		@Override
		public int compareTo(SV o) {
			if(this.sum!=o.sum) {
				return -Long.compare(this.sum, o.sum);
			}else {
				return this.ten.compareTo(o.ten);
			}
		}
		@Override
		public String toString() {
			return String.format("%s %d", ten, sum);
		}
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(new File("ONLINE.in"));
		int t=sc.nextInt();
		sc.nextLine();
		List<SV> list=new ArrayList<>();
		while(t-->0) {
			
			SV sv=new SV();
			sv.ten=sc.nextLine();
			sv.vao=sc.nextLine();
			sv.ra=sc.nextLine();
			SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			try {
				Date s=sdf.parse(sv.vao);
				Date s2=sdf.parse(sv.ra);
				long kc=(s2.getTime()-s.getTime())/60000;
				sv.sum=kc;
				
			} catch (Exception e) {
				// TODO: handle exception
			}
			
			list.add(sv);
		}
		Collections.sort(list);
		for(SV i :list) {
			System.out.println(i);
		}
		
		sc.close();
	}
}
