package core;

import java.util.ArrayList;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class SapXepMaTran {
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(new File("MATRIX.in"));
		int t=sc.nextInt();
		while(t-->0) {
			int n=sc.nextInt();
			int m=sc.nextInt();
			int stt=sc.nextInt()-1;
			int[][] a=new int[n][m];
			for(int i=0;i<n;i++) {
				for(int j=0;j<m;j++) {
					a[i][j]=sc.nextInt();
				}
			}
			List<Integer> list=new ArrayList<>();
			for(int i=0;i<n;i++) {
				list.add(a[i][stt]);
			}
			int cnt=0;
			Collections.sort(list);
			for(int i=0;i<n;i++) {
				for(int j=0;j<m;j++) {
					if(j==stt) {
						System.out.print(list.get(cnt)+" ");
						cnt+=1;
					}else {
						System.out.print(a[i][j]+" ");
					}
				}
				System.out.println();
			}
		}
		sc.close();
	}
}

