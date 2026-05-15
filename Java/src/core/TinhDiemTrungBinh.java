package core;

import java.util.ArrayList;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class TinhDiemTrungBinh {
	private static class SV implements Comparable<SV>{
		private String ten,ma;
		private double m1,m2,m3,tb;
		private int rank;
		@Override
		public int compareTo(SV o) {
			int x= Double.compare(o.tb, this.tb);
			if(x!=0) {
				return x;
			}else {
				return this.ma.compareTo(o.ma);
			}
		}
	}
	public static String chuanHoa(String s) {
		String[] a=s.split("\\s+");
		String res="";
		for(String i:a) {
			res+=i.substring(0,1).toUpperCase()+i.substring(1).toLowerCase()+" ";
		}
		return res.trim();
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(new File("BANGDIEM.in"));
		int n=sc.nextInt();
		List<SV> list=new ArrayList<>();
		for(int i=0;i<n;i++) {
			SV sv=new SV();
			sc.nextLine();
			sv.ma=String.format("SV%02d", (i+1));
			sv.ten=chuanHoa(sc.nextLine().trim());
			sv.m1=sc.nextDouble();
			sv.m2=sc.nextDouble();
			sv.m3=sc.nextDouble();
			sv.tb=(sv.m1*3.0+sv.m2*3.0+sv.m3*2.0)/8.0;
			list.add(sv);
		}
		Collections.sort(list);
		int rank=1;
		for(SV i:list) {
			i.rank=rank++;
		}
		for(int i=0;i<list.size();i++) {
			System.out.printf("%s %s %.2f ",list.get(i).ma,list.get(i).ten, list.get(i).tb);
			if(i!=0&&list.get(i).tb == list.get(i-1).tb) {
				list.get(i).rank=list.get(i-1).rank;
			}
			System.out.println(list.get(i).rank);
		}
		
		sc.close();
	}
}


