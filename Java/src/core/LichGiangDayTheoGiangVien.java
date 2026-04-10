package core;



import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class LichGiangDayTheoGiangVien {
	private static class MH{
		private String ma,ten;
		private int tc;
	}
	private static class HP{
		private String maNhom, maMon;
		private int ngayGD;
		private int kip;
		private String gv;
		private String phongHoc;
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(new File("MONHOC.in"));
		int n=sc.nextInt();
		Map<String, String> map=new HashMap<String, String>();
		List<MH> mhs=new ArrayList<>();
		for(int i=1;i<=n;i++) {
			MH mh=new MH();
			sc.nextLine();
			mh.ma=sc.nextLine();
			mh.ten=sc.nextLine();
			mh.tc=sc.nextInt();
			map.put(mh.ma, mh.ten);
			mhs.add(mh);
		}
		Scanner sc2=new Scanner(new File("LICHGD.in"));
		int m=sc2.nextInt();
		sc2.nextLine();
		List<HP> hps=new ArrayList<>();
		for(int i=1;i<=m;i++) {
			HP hp=new HP();
			hp.maNhom= String.format("HP%03d", i);
			hp.maMon=sc2.nextLine();
			hp.ngayGD=sc2.nextInt();
			hp.kip=sc2.nextInt();
			sc2.nextLine();
			hp.gv=sc2.nextLine();
			hp.phongHoc=sc2.nextLine();
			hps.add(hp);
		}
		String gv=sc2.nextLine();
		Collections.sort(hps, new Comparator<HP>() {

			@Override
			public int compare(HP o1, HP o2) {
				return Integer.compare(o1.ngayGD, o2.ngayGD);
			}
		});
		System.out.printf("LICH GIANG DAY GIANG VIEN %s:\n", gv);
		for(HP hp: hps) {
			if(hp.gv.equals(gv)) {
				System.out.println(hp.maNhom+" "+map.get(hp.maMon)+" "+hp.ngayGD+" "+hp.kip+" "+hp.phongHoc);
			}
		}
		sc.close();
	}
}
