package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class TinhGioChuan {
	private static class MH{
		String ma,ten;
	}
	private static class GV{
		String ma,ten;
		double tg;
	}
	private static class GIO{
		MH mh;
		GV gv;
		double tg;
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc1=new Scanner(new File("MONHOC.in"));
		int n=sc1.nextInt();
		sc1.nextLine();
		Map<String, MH> mapMH=new HashMap<>();
		for(int i=1;i<=n;i++) {
			String s=sc1.nextLine();
			MH mh=new MH();
			String[] a=s.split("\\s+");
			mh.ma=a[0];
			String mon="";
			for(int j=1;j<a.length;j++) {
				mon+=a[j]+" ";
			}
			mh.ten=mon.trim();
			mapMH.put(mh.ma, mh);
		}
		sc1.close();
		Scanner sc2=new Scanner(new File("GIANGVIEN.in"));
		int m=sc2.nextInt();
		sc2.nextLine();
		List<GV> list=new ArrayList<TinhGioChuan.GV>();
		Map<String,GV> mapGV=new HashMap<String, TinhGioChuan.GV>();
		for(int i=1;i<=m;i++) {
			String s=sc2.nextLine();
			GV gv=new GV();
			String[] a=s.split("\\s+");
			gv.ma=a[0];
			String ten="";
			for(int j=1;j<a.length;j++) {
				ten+=a[j]+" ";
			}
			gv.tg=0.0;
			gv.ten=ten.trim();
			mapGV.put(gv.ma, gv);
			list.add(gv);
		}
		sc2.close();
		Scanner sc3=new Scanner(new File("GIOCHUAN.in"));
		int l=sc3.nextInt();
		
		for(int i=1;i<=l;i++) {
			GV gv=mapGV.get(sc3.next());
			MH mh=mapMH.get(sc3.next());
			GIO gio=new GIO();
			gio.gv=gv;
			gio.mh=mh;
			double tg=sc3.nextDouble();
			gv.tg+=tg;
		}
		for(GV gv: list) {
			System.out.printf("%s %.2f\n", gv.ten,gv.tg);
		}
		
		sc3.close();
	}
}
