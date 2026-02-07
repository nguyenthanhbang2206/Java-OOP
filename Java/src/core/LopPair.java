package core;

import java.util.Scanner;

public class LopPair {
	private static class Pair<T1, T2>{
		private T1 x;
		private T2 y;
		public Pair(T1 x, T2 y) {
			super();
			this.x = x;
			this.y = y;
		}
		private boolean nt(Integer n) {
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
			return x +" " + y;
		}
		
		
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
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
