package test;

import java.util.HashMap;
import java.util.Map;

public class Bai2 {
	public static int find(int[] a) {
        if (a == null || a.length == 0) {
            throw new IllegalArgumentException("Mảng rỗng hoặc null");
        }
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : a) {
        	map.put(num, map.getOrDefault(num, 0) + 1);
        }
        int max = a[0];
        int maxCount = 0;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                max = entry.getKey();
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 1, 2};
        System.out.println("Kết quả: " + find(arr)); 
    }
}
