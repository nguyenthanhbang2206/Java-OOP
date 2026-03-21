package core;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.*;

public class SoNguyenToTrongFileNhiPhan {
	private static boolean[] prime= new boolean[10001];
	public static void init() {
		prime[0]=prime[1]=false;
		for(int i=2;i<10001;i++) {
			prime[i]=true;
		}
		for(int i=2;i<=Math.sqrt(10000);i++) {
			if(prime[i]) {
				for(int j=i*i;j<10001;j+=i) {
					prime[j]=false;
				}
			}
		}
	}
	public static void main(String[] args) {
		init();
		try (ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream("SONGUYEN.in")))){
			ArrayList<Integer> list=(ArrayList<Integer>) ois.readObject();
			int[] cnt=new int[10001];
			int maxv=(int) -1e9;
			for(Integer i:list) {
				if(prime[i]) {
					cnt[i]++;
					maxv=Math.max(maxv, i);
				}
			}
			for(int i=2;i<=maxv;i++) {
				if(cnt[i]!=0) {
					System.out.println(i+" "+cnt[i]);
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
	}
}
