package core;

import java.text.DecimalFormat;
import java.util.Scanner;

public class LopTriangle1 {
	private static class Point{
		private double x,y;
		private static Point nextPoint(Scanner sc) {
			Point p = new Point();
			p.x = sc.nextDouble();
			p.y = sc.nextDouble();
			return p;
		}
		private double kc(Point p2) {
			return Math.sqrt(Math.pow((this.x-p2.x), 2) + Math.pow((this.y-p2.y), 2));
		}
		
	}
	private static class Triangle{
		private Point a,b,c;

		public Triangle(Point a, Point b, Point c) {
			super();
			this.a = a;
			this.b = b;
			this.c = c;
		}
		private boolean valid() {
			double ab = a.kc(b);
			double bc = b.kc(c);
			double ca = c.kc(a);
			if(ab <=0 || bc<=0 || ca<=0) {
				return false;
			}
			if(ab + bc <=ca || ab+ca<=bc || bc+ca<=ab) {
				return false;
			}
			return true;
		}
		private double getPerimeter() {
			double ab = a.kc(b);
			double bc = b.kc(c);
			double ca = c.kc(a);
			DecimalFormat df = new DecimalFormat("#.###");
			return Double.parseDouble(df.format(ab+bc+ca));
		}
	}
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- >0){
            Triangle a = new Triangle(Point.nextPoint(sc), Point.nextPoint(sc), Point.nextPoint(sc));
            if(!a.valid()){
                System.out.println("INVALID");
            } else{
                System.out.println(a.getPerimeter());
            }
        }
		sc.close();
	}
}
