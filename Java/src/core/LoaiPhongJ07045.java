package core;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class LoaiPhongJ07045 {
	private static class LoaiPhong implements Comparable<LoaiPhong>{
		private String tt;
		public LoaiPhong(String tt) {
			this.tt=tt;
		}
		
		@Override
		public String toString() {
			return tt;
		}

		@Override
		public int compareTo(LoaiPhong o) {
			String[] a=this.tt.trim().split("\\s+");
			String[] b=o.tt.trim().split("\\s+");
			return a[1].compareTo(b[1]);
		}
		
	}
	public static void main(String[] args) throws IOException {
		ArrayList<LoaiPhong> ds = new ArrayList<>();
        Scanner in = new Scanner(new File("PHONG.in"));
        int n = Integer.parseInt(in.nextLine());
        while(n-->0){
            ds.add(new LoaiPhong(in.nextLine()));
        }
        Collections.sort(ds);
        for(LoaiPhong tmp : ds){
            System.out.println(tmp);
        }
        in.close();
	}
}
