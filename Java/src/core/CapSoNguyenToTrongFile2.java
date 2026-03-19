package core;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.*;

public class CapSoNguyenToTrongFile2 {
	private static boolean[] prime= new boolean[1000001];
	public static void init() {
		prime[0]=prime[1]=false;
		for(int i=2;i<1000001;i++) {
			prime[i]=true;
		}
		for(int i=2;i<=Math.sqrt(1000000);i++) {
			if(prime[i]) {
				for(int j=i*i;j<1000001;j+=i) {
					prime[j]=false;
				}
			}
		}
	}
	public static void main(String[] args) {
		init();
		Set<Integer> list1=new TreeSet<>();
		Set<Integer> list2=new TreeSet<>();
		try (ObjectInputStream ois=new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA1.in")))){
			ArrayList<Integer> arr=(ArrayList<Integer>) ois.readObject();
			for(Integer i:arr) {
				if(prime[i]) {
					list1.add(i);
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		try (ObjectInputStream ois=new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA2.in")))){
			ArrayList<Integer> arr=(ArrayList<Integer>) ois.readObject();
			for(Integer i:arr) {
				list2.add(i);
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		for(Integer a:list1) {
			int b=1000000-a;
			if(a<b&&prime[b]&&list1.contains(b) && !list2.contains(b) && !list2.contains(a)) {
				System.out.println(a+" "+b);
			}
		}
		
	}
}
