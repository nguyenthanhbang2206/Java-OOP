package core;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public class TongChuSo {
	public static int sum(String s) {
		int res=0;
		for(char c:s.toCharArray()) {
			res+= c-'0';
		}
		return res;
	}
	public static void main(String[] args) throws FileNotFoundException, IOException {
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("DATA.in"))){
			ArrayList<String> arr=(ArrayList<String>) ois.readObject();
			Map<BigInteger, Integer> map=new LinkedHashMap<BigInteger, Integer>();
			for(String i:arr) {
				String s="";
				for(char c:i.toCharArray()) {
					if(c>='0' &&c<='9') {
						s+=c;
					}
				}
				BigInteger key=new BigInteger(s);
				map.put(key, sum(s));
			}
			for(Map.Entry<BigInteger,Integer> item:map.entrySet()) {
				System.out.printf("%s %d\n",item.getKey().toString(),item.getValue());
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		
//		ArrayList<String> arr=new ArrayList<String>();
//		arr.add("Jhsf00dklT12uhf780LPPZH");
//		arr.add("AAAAddd0000000000000000001T");
//		ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream("DATA.in"));
//		oos.writeObject(arr);
	}
}
