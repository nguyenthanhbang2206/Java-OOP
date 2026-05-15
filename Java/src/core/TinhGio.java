package core;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class TinhGio {
	private static class Game implements Comparable<Game>{
		private String ma,ten,vao,ra;
		private long tg;

		@Override
		public int compareTo(Game o) {
			return Long.compare(o.tg, this.tg);
		}
		
		
		@Override
		public String toString() {
			long s=tg/1000;
			long gio=(long)Math.floor(s/3600);
			long phut=(s%3600)/ 60;
			return String.format("%s %s %d gio %d phut", ma,ten, gio,phut);
		}
		
	}
	public static void main(String[] args) throws ParseException {
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();
		List<Game> list=new ArrayList<>();
		sc.nextLine();
		for(int i=0;i<n;i++) {
			Game game=new Game();
			game.ma=sc.nextLine();
			game.ten=sc.nextLine();
			game.vao=sc.nextLine();
			game.ra=sc.nextLine();
			SimpleDateFormat sdf=new SimpleDateFormat("HH:mm");
			game.tg=sdf.parse(game.ra).getTime() - sdf.parse(game.vao).getTime();
			
			list.add(game);
		}
		Collections.sort(list);
		for(Game i:list) {
			System.out.println(i);
		}
		sc.close();
	}
}

