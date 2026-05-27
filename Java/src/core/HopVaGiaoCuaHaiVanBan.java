package core;

import java.io.File;
import java.io.*;
import java.util.*;

public class HopVaGiaoCuaHaiVanBan {
	private static class WordSet{
		private Set<String> words = new TreeSet();
		public WordSet(String file) throws FileNotFoundException {
			Scanner sc1=new Scanner(new File(file));
			
			while(sc1.hasNext()) {
				String s=sc1.next().toLowerCase();
				this.words.add(s);
			}
			
		}
		public String union(WordSet wordSet2) {
			Set<String> set=new TreeSet<String>();
			for(String s: wordSet2.words) {
				set.add(s);
			}
			for(String s: this.words) {
				set.add(s);
			}
			String res="";
			for(String s:set) {
				res+=s+" ";
			}
			return res;
		}
		public String intersection(WordSet wordSet2) {
			Set<String> set2=wordSet2.words;
			Set<String> res=new TreeSet<String>();
			for(String s: set2) {
				if(this.words.contains(s)) {
					res.add(s);
				}
			}
			String result="";
			for(String s:res) {
				result+=s+" ";
			}
			return result;
		}
	}
	public static void main(String[] args) throws IOException {
		WordSet s1 = new WordSet("DATA1.in");
        WordSet s2 = new WordSet("DATA2.in");
        System.out.println(s1.union(s2));
        System.out.println(s1.intersection(s2));
        
		
		
	}
}
