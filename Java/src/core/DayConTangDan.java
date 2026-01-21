package core;

import java.util.ArrayList;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class DayConTangDan {
	private static int n;
	private static List<String> res=new ArrayList<String>();
	private static int[] x=new int[100];
	private static int[] arr = new int[100];
	public static void bt(int i) {
		
		for(int j=0;j<=1;j++) {
			x[i]=j;
			if(i==n) {
				int cnt=0;
				String tmp="";
				for(int l=1;l<=n;l++) {
					if(x[l]==1) {
						cnt++;
						tmp+=String.valueOf(arr[l]);
						tmp+=" ";
					}
				}
				if(cnt>1) {
					res.add(tmp);
				}
				
			}else bt(i+1);
		}
	}
	
	public static void main(String[] args) throws FileNotFoundException {
		
		Scanner sc=new Scanner(new File("DAYSO.in"));
		n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			arr[i]=sc.nextInt();
		}
		
		Arrays.sort(arr,1,n+1);
		bt(1);
		Collections.sort(res);
		for(String s : res) {
			System.out.println(s);
		}
		sc.close();
	}
}
