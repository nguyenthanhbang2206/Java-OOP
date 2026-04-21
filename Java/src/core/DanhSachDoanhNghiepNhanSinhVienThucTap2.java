package core;
import java.util.*;

public class DanhSachDoanhNghiepNhanSinhVienThucTap2 {
	private static class DN implements Comparable<DN>{
		private String ma,ten;
		private int sl;
		@Override
		public int compareTo(DN o) {
			if(this.sl != o.sl) {
				return o.sl-this.sl;
			}else {
				return this.ma.compareTo(o.ma);
			}
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		
		List<DN> list=new ArrayList<>();
		while(t-->0) {
			sc.nextLine();
			DN dn=new DN();
			dn.ma=sc.nextLine();
			dn.ten=sc.nextLine();
			dn.sl=sc.nextInt();
			list.add(dn);
		}
		Collections.sort(list);
		int q=sc.nextInt();
		while(q-->0) {
			int a=sc.nextInt();
			int b=sc.nextInt();
			System.out.printf("DANH SACH DOANH NGHIEP NHAN TU %d DEN %d SINH VIEN:\n",a,b);
			
			for(DN dn:list) {
				if(dn.sl>=a && dn.sl<=b) {
					System.out.println(dn.ma+" "+dn.ten+" "+dn.sl);
				}
				
			}
		}
		
		sc.close();
	}
}

