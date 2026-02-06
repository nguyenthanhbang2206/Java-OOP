package core;

import java.util.Scanner;

public class DienTichHinhTronNgoaiTiepTamGiac {
	
		private static class Point{
			private double x,y;

			public Point(double x, double y) {
				super();
				this.x = x;
				this.y = y;
			}
			public double kc(Point p2) {
				return Math.sqrt(Math.pow((this.x-p2.x), 2) + Math.pow((this.y-p2.y), 2));
			}
		}
		
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			int tc=sc.nextInt();
			while(tc-->0) {
				Point p1 = new Point(sc.nextDouble(), sc.nextDouble());
				Point p2 = new Point(sc.nextDouble(), sc.nextDouble());
				Point p3 = new Point(sc.nextDouble(), sc.nextDouble());
				double p12=p1.kc(p2);
				double p13=p1.kc(p3);
				double p23=p2.kc(p3);
				if(p12<=0 || p13<=0 || p23<=0) {
					System.out.println("INVALID");
				}else {
					if(p12+p13 <=p23 || p12+p23<=p13 || p13+p23<=p12) {
						System.out.println("INVALID");
					}else {
						double s=Math.sqrt((p12+p13+p23) *(p12+p13-p23) * (p12-p13+p23) * (-p12+p13+p23));
						double r=(p12*p13*p23)/s;
						System.out.printf("%.3f", Math.PI * r*r);
					}
					System.out.println();
				}
			}
			sc.close();
		}
	

}
