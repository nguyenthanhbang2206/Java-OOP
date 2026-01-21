package core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

class Time implements Comparable<Time>{
	int h,m,s;
	public Time() {
		
	}
	public Time(int h, int m, int s) {
		super();
		this.h = h;
		this.m = m;
		this.s = s;
	}

	public int getH() {
		return h;
	}

	public void setH(int h) {
		this.h = h;
	}

	public int getM() {
		return m;
	}

	public void setM(int m) {
		this.m = m;
	}

	public int getS() {
		return s;
	}

	public void setS(int s) {
		this.s = s;
	}
	@Override
	public int compareTo(Time o) {
		if(this.h != o.h) {
			return this.h - o.h;
		}
		else if(this.m != o.m) {
			return this.m - o.m;
		}
		else {
			return this.s - o.s;
		}
	}
	
	
}

public class SapXepThoiGian {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		List<Time> a=new ArrayList<>();
		for(int i=1;i<=n;i++) {
			a.add(new Time(sc.nextInt(), sc.nextInt(), sc.nextInt()));
		}
		Collections.sort(a);
		for(Time item : a) {
			System.out.println(item.getH() + " " + item.getM() + " " + item.getS());
		}
		
		sc.close();
	}
}
