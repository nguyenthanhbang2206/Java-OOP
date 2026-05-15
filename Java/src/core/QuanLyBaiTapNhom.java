package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class QuanLyBaiTapNhom {
	private static class SV{
		String ma,ten,sdt;
	}
	private static class BT{
		String ten;
		int nhom;
	}
	private static class Nhom{
		SV sv;
		BT bt;
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc1=new Scanner(new File("SINHVIEN.in"));
		int n=sc1.nextInt();
		sc1.nextLine();
		Map<String , SV> mapSV=new HashMap<String, QuanLyBaiTapNhom.SV>();
		for(int i=1;i<=n;i++) {
			SV sv=new SV();
			sv.ma=sc1.nextLine();
			sv.ten=sc1.nextLine();
			sv.sdt=sc1.nextLine();
			mapSV.put(sv.ma, sv);
		}
		sc1.close();
		
		Scanner sc2=new Scanner(new File("BAITAP.in"));
		int m=sc2.nextInt();
		sc2.nextLine();
		Map<Integer,BT> mapBT=new HashMap<Integer, QuanLyBaiTapNhom.BT>();
		for(int i=1;i<=m;i++) {
			BT bt=new BT();
			bt.ten=sc2.nextLine();
			bt.nhom=i;
			mapBT.put(i,bt);
		}
		sc2.close();
		Scanner sc3=new Scanner(new File("NHOM.in"));
		List<Nhom> nhoms=new ArrayList<QuanLyBaiTapNhom.Nhom>();
		for(int i=1;i<=n;i++) {
			Nhom nhom=new Nhom();
			String masv=sc3.next();
			SV sv=mapSV.get(masv);
			BT bt=mapBT.get(sc3.nextInt());
			nhom.sv=sv;
			nhom.bt=bt;
			nhoms.add(nhom);
		}
		Collections.sort(nhoms,new Comparator<Nhom>() {

			@Override
			public int compare(Nhom o1, Nhom o2) {
				
				return o1.sv.ma.compareTo(o2.sv.ma);
			}
		});
		for(Nhom i:nhoms) {
			System.out.println(i.sv.ma+" "+i.sv.ten+" "+i.sv.sdt+" "+i.bt.nhom+" "+i.bt.ten);
		}
		sc3.close();
		
		
	}
}
