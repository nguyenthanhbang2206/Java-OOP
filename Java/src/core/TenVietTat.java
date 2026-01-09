package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


public class TenVietTat {
	private static class Person implements Comparable<Person>{
		private String ten, vt;

		@Override
		public int compareTo(Person o) {
			String[] a=this.ten.split("\\s+");
			String[] b=o.ten.split("\\s+");
			if(!a[a.length-1].equals(b[b.length-1])) {
				return a[a.length-1].compareTo(b[b.length-1]);
			}else {
				return a[0].compareTo(b[0]);
			}
		}
		
		
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(new File("DANHSACH.in"));
		int n=sc.nextInt();
		List<Person> list=new ArrayList<>();
		sc.nextLine();
		for(int i=0;i<n;i++) {
			Person ps=new Person();
			ps.ten=sc.nextLine();
			String vt="";
			String[] a=ps.ten.split("\\s+");
			for(int j=0;j<a.length;j++) {
				String item=a[j];
				vt+=item.substring(0,1).toUpperCase();
				if(j!=a.length-1) {
					vt+=".";
				}
			}
			ps.vt=vt;
			list.add(ps);
		}
		Collections.sort(list);
		int q=sc.nextInt();
		while(q-->0) {
			String s=sc.next();
			
			for(Person i: list) {
				if(i.vt.length()!=s.length()) {
					continue;
				}
				String[] a1=s.split("\\.");
				String[] a2=i.vt.split("\\.");
				boolean check=true;
				for(int j=0;j<a1.length;j++) {
					if(!a1[j].equals("*")) {
						if(!a1[j].equals(a2[j])) {
							check=false;
							break;
						}
					}
				}
				if(check) {
					System.out.println(i.ten);
				}
			}
		}
		sc.close();
	}
}
