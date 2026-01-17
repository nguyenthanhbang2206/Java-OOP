package core;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class LietKeTheoThuTuXuatHien {
	public static void main(String[] args) throws FileNotFoundException {
		ArrayList<String> word1=new ArrayList<String>();
		ArrayList<String> word2=new ArrayList<String>();
		Map<String, Integer> map=new HashMap<>();
		try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream("NHIPHAN.in"))) {
			ArrayList<String> list = (ArrayList<String>) ois.readObject();
			for(String i:list) {
				String[] a =i.split("\\s+");
				for(String x:a) {
					map.put(x.toLowerCase(), 1);
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		
		Scanner sc = new Scanner(new File("VANBAN.in"));
		while(sc.hasNext()){
			String s=sc.next().toLowerCase();
			if(map.containsKey(s)) {
				System.out.println(s);
				map.remove(s);
			}
		}
	}
}
