package TH2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;





public class Main {
	public static boolean check(String s) {
		if(s.charAt(s.length()-1) == '.' || s.charAt(s.length()-1) == '!'||s.charAt(s.length()-1) == '?') {
			return true;
		}
		else {
			return false;
		}
	}
	public static String chuanHoa(String s) {
		String[] a=s.split("\\s+");
		String d=a[0];
		if(a[a.length-1].contains(".")) {
			a[a.length-1]=a[a.length-1].replace(".", "");
		}
		else if(a[a.length-1].contains("!")) {
			a[a.length-1]=a[a.length-1].replace("!", "");
		}
		else if(a[a.length-1].contains("?")) {
			a[a.length-1]=a[a.length-1].replace("?", "");
		}
		
		

		a[0]=d.substring(0,1).toUpperCase()+d.substring(1).toLowerCase();
		return String.join(" ", a);
	}
	public static void main(String[] args) throws FileNotFoundException {
		Scanner sc=new Scanner(new File("DATA.in"));
		String tmp="";
		List<String> list=new ArrayList<String>();
		while(sc.hasNext()) {
			String s=sc.next();
			if(s.length()==1&&s.equals(".") || s.equals("?")||s.equals("!")) {
				continue;
			}
			tmp+=s.toLowerCase()+" ";
			if(check(s)) {
				tmp=chuanHoa(tmp);
				list.add(tmp);
				tmp="";
			}
		}
		for(String i:list) {
			System.out.println(i.trim());
		}
		
		sc.close();
	}
}

