package core;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class LopPairGeneric {
	private static class Pair<X, Y> {
		private X x;
		private Y y;
		public Pair(X x, Y y) {
			super();
			this.x = x;
			this.y = y;
		}
		public boolean nt(Integer n) {
			if(n<2) {
				return false;
			}
			for(int i=2;i<=Math.sqrt(n);i++) {
				if(n%i==0) {
					return false;
				}
			}
			return true;
		}
		public boolean isPrime() {
			return nt((Integer)x) && nt((Integer)y);
		}
		@Override
		public String toString() {
			return x+" "+y;
		}
		
	}
	public static void main(String[] args) throws IOException {
		 Scanner sc = new Scanner(new File("DATA.in"));
	        int t = sc.nextInt();
	        while(t-->0){
	            int n = sc.nextInt();
	            boolean check = false;
	            for(int i = 2; i <= 2*Math.sqrt(n); i++){
	                Pair<Integer, Integer> p = new Pair<>(i, n-i);
	                if(p.isPrime()){
	                    System.out.println(p);
	                    check = true;
	                    break; 
	                }
	            }
	            if(!check) System.out.println(-1);
	        }
		 sc.close();
	}
}
