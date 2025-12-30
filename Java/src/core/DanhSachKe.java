package core;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class DanhSachKe {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[][] a=new int[n+1][n+1];
		Map<Integer, ArrayList<Integer>> map = new TreeMap<>();
		for(int i=1;i<=n;i++) {
			ArrayList<Integer> arr=new ArrayList<>();
			for(int j=1;j<=n;j++) {
				int x=sc.nextInt();
				if(x==1) {
					arr.add(j);
				}
			}
			map.put(i, arr);
		}
		for(Map.Entry<Integer, ArrayList<Integer>> item : map.entrySet()) {
			Integer key=item.getKey();
			System.out.print("List("+key+") = ");
			for(Integer x: item.getValue()) {
				System.out.print(x+" ");
			}
			System.out.println();
		}
		
		
		sc.close();
	}
}
