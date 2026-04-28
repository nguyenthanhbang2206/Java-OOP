package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class HoaDon2 {
	private static class KH{
		private String ma,ten,gt,ns,dc;
	}
	private static class MH{
		String ma,ten,dv;
		int mua,ban;
	}
	private static class HD{
		String ma;
		KH kh;
		MH mh;
		int sl;
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc1=new Scanner(new File("KH.in"));
		int n=sc1.nextInt();
		List<KH> khs=new ArrayList<>();
		Map<String,KH> mapKH=new HashMap<String, HoaDon2.KH>();
		sc1.nextLine();
		for(int i=1;i<=n;i++) {
			KH kh=new KH();
			kh.ten=sc1.nextLine();
			kh.gt=sc1.nextLine();
			kh.ns=sc1.nextLine();
			kh.dc=sc1.nextLine();
			kh.ma=String.format("KH%03d", i);
			mapKH.put(kh.ma, kh);
			khs.add(kh);
		}
		sc1.close();
		Scanner sc2=new Scanner(new File("MH.in"));
		int m=sc2.nextInt();
		Map<String, MH> mapMH=new HashMap<String, HoaDon2.MH>();
		for(int i=1;i<=m;i++) {
			MH mh=new MH();
			sc2.nextLine();
			mh.ma=String.format("MH%03d", i);
			mh.ten=sc2.nextLine();
			mh.dv=sc2.nextLine();
			mh.mua=sc2.nextInt();
			mh.ban=sc2.nextInt();
			mapMH.put(mh.ma, mh);
		}
		sc2.close();
		Scanner sc3=new Scanner(new File("HD.in"));
		int l=sc3.nextInt();
		List<HD> hds=new ArrayList<HoaDon2.HD>();
		for(int i=1;i<=l;i++) {
			String maKH=sc3.next();
			String maMH=sc3.next();
			KH kh=mapKH.get(maKH);
			MH mh=mapMH.get(maMH);
			HD hd=new HD();
			
			hd.ma=String.format("HD%03d", i);
			hd.kh=kh;
			hd.mh=mh;
			hd.sl=sc3.nextInt();
			hds.add(hd);
		}
		for(HD i:hds) {
			System.out.println(i.ma+" "+i.kh.ten+" "+i.kh.dc+" "+i.mh.ten+" "+i.mh.dv+" "+i.mh.mua+" "+i.mh.ban+" "+i.sl+" "+(i.sl*i.mh.ban));
		}
		sc3.close();
	}
}
