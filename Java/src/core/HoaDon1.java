package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class HoaDon1 {
	private static class SP{
		private String ma,ten;
		long loai1,loai2;
	}
	private static class HD{
		String ma,tensp;
		int sl;
		long giam, tra;
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc1=new Scanner(new File("DATA1.in"));
		int n=sc1.nextInt();
		List<SP> sps=new ArrayList<HoaDon1.SP>();
		Map<String,SP> map=new HashMap<String, HoaDon1.SP>();
		for(int i=1;i<=n;i++) {
			SP sp=new SP();
			sc1.nextLine();
			sp.ma=sc1.nextLine();
			sp.ten=sc1.nextLine();
			sp.loai1=sc1.nextLong();
			sp.loai2=sc1.nextLong();
			map.put(sp.ma, sp);
			sps.add(sp);
		}
		sc1.close();
		Scanner sc2=new Scanner(new File("DATA2.in"));
		int m=sc2.nextInt();
		List<HD> hds=new ArrayList<HoaDon1.HD>();
		for(int i=1;i<=m;i++) {
			HD hd=new HD();
			hd.ma=sc2.next();
			hd.ma+="-" + String.format("%03d", i);
			hd.sl=sc2.nextInt();
			SP sp=map.get(hd.ma.substring(0,2));
			hd.tensp=sp.ten;
			if(hd.ma.charAt(2)=='1') {
				hd.tra=hd.sl*sp.loai1;
			}else {
				hd.tra=hd.sl*sp.loai2;
			}
			if(hd.sl>=150){
				hd.giam= (long) (0.5*hd.tra);
			}else if(hd.sl>=100){
				hd.giam=(long) (0.3*hd.tra);
			}else if(hd.sl>=50) {
				hd.giam=(long) (0.15*hd.tra);
			}
			hd.tra-=hd.giam;
			hds.add(hd);
		}
		for(HD i:hds) {
			System.out.println(i.ma+" "+i.tensp+" "+i.giam+" "+i.tra);
		}
	}
}
