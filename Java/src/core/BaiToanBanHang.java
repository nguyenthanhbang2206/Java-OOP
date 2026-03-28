package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class BaiToanBanHang {
	private static class Kh{
		private String ma,ten,gt,ns,dc;

		public Kh(int id, String ten, String gt, String ns, String dc) {
			super();
			this.ma = String.format("KH%03d", id);
			this.ten = ten;
			this.gt = gt;
			this.ns = ns;
			this.dc = dc;
		}
		
	}
	private static class Mh{
		private String ma,ten,dv;
		private int mua,ban;
		public Mh(int id, String ten, String dv, int mua, int ban) {
			super();
			this.ma = String.format("MH%03d", id);
			this.ten = ten;
			this.dv = dv;
			this.mua = mua;
			this.ban = ban;
		}
		
	}
	private static class Hd{
		private String ma;
		private String kh;
		private String mh;
		private int sl;
		public Hd(int id, String kh, String mh, int sl) {
			super();
			this.ma = String.format("HD%03d", id);
			this.kh = kh;
			this.mh = mh;
			this.sl = sl;
		}
		
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc1=new Scanner(new File("KH.in"));
		Scanner sc2=new Scanner(new File("MH.in"));
		Scanner sc3=new Scanner(new File("HD.in"));
		int n=sc1.nextInt();
		int m=sc2.nextInt();
		int p=sc3.nextInt();
		List<Kh> khs=new ArrayList<>();
		List<Mh> mhs=new ArrayList<>();
		List<Hd> hds=new ArrayList<>();
		sc1.nextLine();
		Map<String, Object> map=new HashMap<String, Object>();
		for(int i=1;i<=n;i++) {
			Kh kh=new Kh(i, sc1.nextLine(),sc1.nextLine(),sc1.nextLine(),sc1.nextLine());
			khs.add(kh);
			map.put(kh.ma, kh);
		}
		for(int i=1;i<=m;i++) {
			sc2.nextLine();
			Mh mh=new Mh(i, sc2.nextLine(),sc2.nextLine(),sc2.nextInt(),sc2.nextInt());
			mhs.add(mh);
			map.put(mh.ma, mh);
		}
		for(int i=1;i<=p;i++) {
			hds.add(new Hd(i, sc3.next(),sc3.next(),sc3.nextInt()));
		}
		for(Hd hd:hds) {
			String maKh=hd.kh;
			String maMh=hd.mh;
			Kh kh=(Kh) map.get(maKh);
			Mh mh=(Mh)map.get(maMh);
			long tt=hd.sl*mh.ban;
			System.out.println(hd.ma+" "+kh.ten+" "+kh.dc+" "+mh.ten+" "+mh.dv+" "+mh.mua+" "+mh.ban+" "+hd.sl+" "+tt);
		}
		
		sc1.close();
	}
}
