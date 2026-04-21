package core;

import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Scanner;

public class DanhSachTrungTuyen {
	private static class TS implements Comparable<TS>{
		private String ma, ten;
		private double toan, ly, hoa, cong, tong;
		public void chuanHoa() {
			String[] a=ten.split("\\s+");
			String res="";
			for(String i:a) {
				
				StringBuilder sb=new StringBuilder(i);
				res+=sb.substring(0,1).toUpperCase()+sb.substring(1).toLowerCase()+" ";
			}
			ten= res.trim();
		}
		@Override
		public int compareTo(TS o) {
			if(o.tong != this.tong) {
				return -Double.compare(this.tong, o.tong);
			}else {
				return this.ma.compareTo(o.ma);
			}
			
		}
	}
	
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(new File("THISINH.in"));
		int n=sc.nextInt();
		TS[] list=new TS[n];
		for(int i=0;i<n;i++) {
			list[i]=new TS();
			sc.nextLine();
			list[i].ma=sc.nextLine().trim();
			list[i].ten=sc.nextLine().trim();
			list[i].toan=sc.nextDouble();
			list[i].ly=sc.nextDouble();
			list[i].hoa=sc.nextDouble();
			list[i].chuanHoa();
			if(list[i].ma.charAt(2) == '1') {
				list[i].cong=0.5;
			}else if(list[i].ma.charAt(2) == '2') {
				list[i].cong=1.0;
			}else if(list[i].ma.charAt(2) == '3') {
				list[i].cong=2.5;
			}
			list[i].tong=(list[i].toan*2)+list[i].ly+list[i].hoa+list[i].cong;
		}
		int sl=sc.nextInt();
		Arrays.sort(list);
		double diemChuan = list[sl-1].tong;
		System.out.printf("%.1f", diemChuan);
		System.out.println();
		for(TS i:list) {
			System.out.print(i.ma+" "+i.ten+" "+new BigDecimal(i.cong).stripTrailingZeros().toPlainString()+" "+new BigDecimal(i.tong).stripTrailingZeros().toPlainString()+" ");
			if(i.tong >= diemChuan) {
				System.out.println("TRUNG TUYEN");
			}else {
				System.out.println("TRUOT");
			}
		}
		
		
		sc.close();
	}
}



