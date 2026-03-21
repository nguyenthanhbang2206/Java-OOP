package test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class Bai3 {
	 public static int[] sortByFrequency(int[] a) {
	       Map<Integer, Integer> map = new HashMap<>();
	        for (int num : a) {
	        	map.put(num, map.getOrDefault(num, 0) + 1);
	        }
	        List<Integer> list = new ArrayList<>();
	        for (int num : a) {
	            list.add(num);
	        }
	        list.sort((x, y) -> {
	            int freqCompare = map.get(y) - map.get(x);
	            if (freqCompare == 0) {
	                return x - y;
	            }
	            return freqCompare;
	        });
	        return list.stream().mapToInt(i -> i).toArray();
	 }
	 public static void main(String[] args) {
	       int[] arr1 = {4, 4, 1, 2, 2, 2, 3};
	        int[] result1 = sortByFrequency(arr1);
	        System.out.println(Arrays.toString(result1));
	
	        int[] arr2 = {5, 6, 5, 7, 6, 8};
	        int[] result2 = sortByFrequency(arr2);
	        System.out.println(Arrays.toString(result2));
	
	 }
}
