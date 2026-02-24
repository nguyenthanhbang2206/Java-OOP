package core;

import java.util.*;

public class WordSetMain {
	private static class WordSet{
		private String s;

		public WordSet(String s) {
			super();
			this.s = s;
		}
		public String union(WordSet wordSet2){
			Set<String> set=new TreeSet<>();
			String[] a = this.s.toLowerCase().split("\\s+");
			String[] b=wordSet2.s.toLowerCase().split("\\s+");
			for(String i:a) {
				set.add(i);
			}
			for(String i:b) {
				set.add(i);
			}
			String res="";

			for(String i: set) {
				res+=i+" ";
			}
			return res;
		}
		public String intersection(WordSet wordSet2){
			Map<String,Integer> map=new TreeMap<>();
			String[] a = this.s.toLowerCase().split("\\s+");
			String[] b=wordSet2.s.toLowerCase().split("\\s+");
			for(String i:a) {
				map.put(i, 1);
			}
			for(String i:b) {
				if(map.containsKey(i)) {
					map.put(i,2);
				}
			}
			String res="";
			for(Map.Entry<String, Integer> item : map.entrySet()) {
				if(item.getValue() == 2) {
					res+=item.getKey()+" ";
				}
			}
			return res;
		}
	}
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
        WordSet s1 = new WordSet(in.nextLine());
        WordSet s2 = new WordSet(in.nextLine());
        System.out.println(s1.union(s2));
        System.out.println(s1.intersection(s2));
		in.close();
	}
}
