package TH3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class TimNV {
	private static class NV implements Comparable<NV>{
		private String cv;
		private String hs;
		private String id;
		private String name;
		public NV(String idStr, String name) {
			cv=idStr.substring(0,2);
			hs=idStr.substring(2,4);
			id=idStr.substring(4);
			this.name=name.trim();
			int order=Integer.parseInt(id);
			if(cv.equals("GD") && order>1)cv="NV";
			else if((cv.equals("TP") || (cv.equals("PP"))) &&order>3)cv="NV";
		}
		@Override
		public int compareTo(NV o) {
			if(!hs.equals(o.hs)) {
				return -hs.compareTo(o.hs);
			}
			return id.compareTo(o.id);
		}
		@Override
		public String toString() {
			return String.format("%s %s %s %s", name,cv,id,hs);
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		sc.nextLine();
		ArrayList<NV> a=new ArrayList<TimNV.NV>();
		int c=0;
		int d=0;
		int e=0;
		for(int i=0;i<n;i++) {
			String s=sc.nextLine().trim();
			String idStr="";
			String name="";
			for(int j=0;j<s.length();j++) {
				if(s.charAt(j)!=' ')idStr+=s.charAt(j);
				else {
					name=s.substring(j+1);
					break;
				}
			}
			NV b=new NV(idStr,name);
			if(idStr.contains("GD")) {
				if(c<1) {
					c++;
				}else {
					b.cv="NV";
				}
			}else if(idStr.contains("TP")) {
				if(d<3)d++;
				else b.cv="NV";
			}else if(idStr.contains("PP")) {
				if(e<3)e++;
				else b.cv="NV";
			}
			a.add(b);
		}
		Collections.sort(a);
		int m=sc.nextInt();
		sc.nextLine();
		while(m-->0) {
			String s=sc.nextLine().toLowerCase();
			for(NV x:a) {
				if(x.name.toLowerCase().contains(s)) {
					System.out.println(x);
				}
			}
			System.out.println();
		}
		sc.close();
	}
	

}


