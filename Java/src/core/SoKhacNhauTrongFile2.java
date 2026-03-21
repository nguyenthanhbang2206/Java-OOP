package core;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Map;
import java.util.TreeMap;

public class SoKhacNhauTrongFile2 {
	public static void main(String[] args) throws FileNotFoundException{
		Map<Integer, Integer> map = new TreeMap<Integer, Integer>();
		try(DataInputStream d = new DataInputStream(new FileInputStream("DATA.IN"))) {
			for(int i=0;i<100000;i++){
				int x=d.readInt();
				if(map.containsKey(x)) {
					map.put(x, map.get(x) + 1);
				}else {
					map.put(x, 1);
				}
			}
			for(Map.Entry<Integer, Integer> items: map.entrySet()) {
				System.out.println(items.getKey() + " "+items.getValue());
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		
	}
}
