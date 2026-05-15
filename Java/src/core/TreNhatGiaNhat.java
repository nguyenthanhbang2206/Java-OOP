package core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


public class TreNhatGiaNhat {
	private static class Person implements Comparable<Person>{
		private String name;
		private int nam,thang,ngay;
		@Override
		public int compareTo(Person o) {
			if(this.nam!=o.nam) {
				return this.nam-o.nam;
			}else if(this.thang!=o.thang) {
				return this.thang - o.thang;
			}else {
				return this.ngay-o.ngay;
			}
		}
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		List<Person> list=new ArrayList<>();
		for(int i=1;i<=t;i++) {
			Person person=new Person();
			person.name=sc.next();
			String s=sc.next();
			person.nam=Integer.parseInt(s.substring(s.lastIndexOf("/")+1));
			person.thang=Integer.parseInt(s.substring(3,5));
			person.ngay=Integer.parseInt(s.substring(0,2));
			
			list.add(person);
		}
		Collections.sort(list);
		
		System.out.println(list.get(list.size()-1).name);
		System.out.println(list.get(0).name);
		sc.close();
	}
}

