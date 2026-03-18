package core;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.*;

public class CapSoNguyenToTrongFile1 {
	public static boolean nt(int x) {
		if(x<2) {
			return false;
		}
		for(int i=2;i<=Math.sqrt(x);i++) {
			if(x%i==0) {
				return false;
			}
		}
		return true;
	}
	private static class Pair{
		int f,s;

		public Pair(int f, int s) {
			super();
			this.f = f;
			this.s = s;
		}

		
		
		
	}
	public static void main(String[] args) {
		List<Integer> list=new ArrayList<>();
		List<Integer> list2=new ArrayList<>();
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA1.in"))){
			ArrayList<Integer> arr1 = (ArrayList<Integer>) ois.readObject();
			for(Integer i: arr1) {
				if(nt(i)) {
					list.add(i);
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA2.in"))){
			ArrayList<Integer> arr1 = (ArrayList<Integer>) ois.readObject();
			for(Integer i: arr1) {
				if(nt(i)) {
					list2.add(i);
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		Set<Integer> arr=new TreeSet(list);
		Set<Integer> set=new HashSet<>(list2);
		Collections.sort(list);
		Collections.sort(list2);
		for(int a:arr) {
			int b=1000000-a;
			
			if(a<b&&set.contains(b)) {
				System.out.println(a+" "+b);
			}
		}
		
	}
}
