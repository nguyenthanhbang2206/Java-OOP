package core;


import java.util.*;

public class CauLacBoBongDa2 {
	private static class Club{
		private String ma,ten;
		private int gia;
	}
	private static class Match{
		private String ma, club;
		long doanhThu;
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		List<Club> list=new ArrayList<>();
		Map<String,Club> map=new HashMap<String, CauLacBoBongDa2.Club>();
		while(t-->0) {
			sc.nextLine();
			Club club=new Club();
			club.ma=sc.nextLine();
			club.ten=sc.nextLine();
			club.gia=sc.nextInt();
			map.put(club.ma, club);
			list.add(club);
		}
		int n=sc.nextInt();
		List<Match> list2=new ArrayList<CauLacBoBongDa2.Match>();
		while(n-->0) {
			String maTran=sc.next();
			String clubName=maTran.substring(1,3);
			Club club=map.get(clubName);
			int sl=sc.nextInt();
			Match match=new Match();
			match.ma=maTran;
			match.club=club.ten;
			match.doanhThu=sl*club.gia;
			list2.add(match);
		}
		Collections.sort(list2,new Comparator<Match>() {

			@Override
			public int compare(Match o1, Match o2) {
				if(o1.doanhThu!=o2.doanhThu) {
					return Long.compare(o2.doanhThu, o1.doanhThu);
				}
				return o1.club.compareTo(o2.club);
			}
		});
		for(Match match : list2) {
			System.out.println(match.ma+" "+match.club+" "+match.doanhThu);
		}
		sc.close();
	}
}
