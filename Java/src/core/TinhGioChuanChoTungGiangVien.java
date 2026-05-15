package core;



import java.util.*;

public class TinhGioChuanChoTungGiangVien {
	private static class MH{
		private String ma,ten;
	}
	private static class Teaching{
		private String maGV,maMH;
		private double gio;
	}
	private static class GV{
		private String ma, ten;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		sc.nextLine();
		Map<String, String> mapMH=new HashMap<String, String>();
		List<MH> mhs=new ArrayList<TinhGioChuanChoTungGiangVien.MH>();
		for(int i=1;i<=n;i++) {
			String[] a=sc.nextLine().trim().split("\\s+");
			String ten="";
			for(int j=1;j<a.length;j++) {
				ten+=a[j]+" ";
			}
			MH mh=new MH();
			mh.ma=a[0];mh.ten=ten.trim();
			mapMH.put(mh.ma, mh.ten);
			mhs.add(mh);
		}
		
		int m=sc.nextInt();
		sc.nextLine();
		Map<String, Object> map=new HashMap<String, Object>();
		List<GV> gvs=new ArrayList<>();
		for(int i=1;i<=m;i++) {
			String[] a=sc.nextLine().trim().split("\\s+");
			String ten="";
			for(int j=1;j<a.length;j++) {
				ten+=a[j]+" ";
			}
			GV gv=new GV();
			gv.ma=a[0];gv.ten=ten.trim();
			map.put(gv.ma, gv);
			gvs.add(gv);
		}
		int p=sc.nextInt();
		List<Teaching> teaches =new ArrayList<TinhGioChuanChoTungGiangVien.Teaching>();
		for(int i=1;i<=p;i++) {
			String maGV=sc.next();
			String maMH = sc.next();
			double gio=sc.nextDouble();
			Teaching t = new Teaching();
			t.gio=gio;
			t.maGV=maGV;
			t.maMH=maMH;
			teaches.add(t);
		}

		String maGV=sc.next();
		GV gv=(GV) map.get(maGV);
		System.out.printf("Giang vien: %s\n", gv.ten);
		double sum=0.0;
		for(Teaching teaching : teaches) {
			if(teaching.maGV.equals(maGV)) {
				System.out.println(mapMH.get(teaching.maMH)+" "+teaching.gio);
				sum+=teaching.gio;
			}
			
		}
		System.out.printf("Tong: %.2f", sum);
		sc.close();
		
	}
}

