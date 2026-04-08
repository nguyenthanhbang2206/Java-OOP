package core;

import java.util.*;

public class BangTinhGioChuan {
	private static class GV{
		private String ma, ten;
		private double gio=0.0;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		sc.nextLine();
		for(int i=1;i<=n;i++) {
			sc.nextLine();
		}
		
		int m=sc.nextInt();
		sc.nextLine();
		Map<String, Object> map=new HashMap<String, Object>();
		List<GV> list=new ArrayList<>();
		for(int i=1;i<=m;i++) {
			String[] a=sc.nextLine().trim().split("\\s+");
			String ten="";
			for(int j=1;j<a.length;j++) {
				ten+=a[j]+" ";
			}
			GV gv=new GV();
			gv.ma=a[0];gv.ten=ten.trim();
			map.put(gv.ma, gv);
			list.add(gv);
		}
		int p=sc.nextInt();
		for(int i=1;i<=p;i++) {
			String maGV=sc.next();
			String maMH = sc.next();
			double gio=sc.nextDouble();
			GV gv = (GV) map.get(maGV);
			gv.gio+=gio;
		}
		for(GV gv:list) {
			System.out.printf("%s %.2f\n", gv.ten, gv.gio);
		}
		sc.close();
		
	}
}

