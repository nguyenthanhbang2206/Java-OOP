package core;



import java.util.ArrayList;
import java.util.*;

public class SapXepKetQuaXetTuyen {
	private static class TS{
		private String ten,ns,ma,xl;
		private double lt,th;
		private int tb;
		private int age;
		
		public TS(int id,String ten, String ns, double lt, double th) {
			super();
			this.ma=String.format("PH%02d", id);
			this.ten = ten;
			this.ns = ns;
			this.lt = lt;
			this.th = th;
		}
		
	
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		List<TS> list=new ArrayList<TS>();
		int n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			sc.nextLine();
			TS ts=new TS(i,sc.nextLine(),sc.nextLine(),sc.nextDouble(),sc.nextDouble());
			double tb=(ts.lt+ts.th)/2.0;
			
			if(ts.lt >=8 && ts.th>=8) {
				tb+=1.0;
			}else if(ts.lt >=7.5 && ts.th>=7.5){
				tb+=0.5;
			}
			ts.tb = (int) Math.round(tb);
			if(ts.tb>10) {
				ts.tb=10;
			}
			if(ts.tb < 5) {
				ts.xl="Truot";
			}else if(ts.tb <= 6) {
				ts.xl="Trung binh";
			}else if(ts.tb ==7) {
				ts.xl="Kha";
			}else if(ts.tb ==8) {
				ts.xl="Gioi";
			}if(ts.tb ==9 || ts.tb ==10) {
				ts.xl="Xuat sac";
			}
			Integer y=Integer.parseInt(ts.ns.substring(6));
			ts.age = 2021-y;
			list.add(ts);
		}
		Collections.sort(list,new Comparator<TS>() {

			@Override
			public int compare(TS o1, TS o2) {
				return Integer.compare(o2.tb, o1.tb);
			}
		
		});
		for(TS ts: list) {
			System.out.println(ts.ma+" "+ts.ten+" "+ts.age+" "+ts.tb+" "+ts.xl);
		}
		
		
		
		sc.close();
	}
}

