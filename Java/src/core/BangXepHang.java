package core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.*;

public class BangXepHang {
	private static class Sv implements Comparable<Sv>{
		private String name;
		private int dung, submit;
		public Sv(String name, int dung, int submit) {
			super();
			this.name = name;
			this.dung = dung;
			this.submit = submit;
		}
		@Override
		public int compareTo(Sv o) {
			if(this.dung != o.dung) {
				return o.dung - this.dung;
			}else if(this.submit != o.submit) {
				return this.submit - o.submit;
			}else {
				return this.name.compareTo(o.name);
			}
		}
		@Override
		public String toString() {
			return String.format("%s %d %d", name, dung,submit);
		}
		
		
	}
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
	
		List<Sv> list=new ArrayList<>();
		for(int i=0;i<n;i++) {
			sc.nextLine();
			list.add(new Sv(sc.nextLine(), sc.nextInt(), sc.nextInt()));
			
		}
		Collections.sort(list);
		for(Sv i:list) {
			System.out.println(i);
		}
		sc.close();
	}
}
