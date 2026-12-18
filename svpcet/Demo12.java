package svpcet;
import java.util.*;
public class Demo12 {
	public static void main(String[] args) {
		ArrayList<String> s=new ArrayList<>();
		s.add("Bhavya");
		s.add("keerthi");
		s.add("mounika");
		s.add("manasa");
		s.add("padma");
		s.add("motu");
		System.out.println("students"+s);
		System.out.println(s.get(0));
		s.set(1,"Deepu");
		System.out.println("students"+s);
		s.remove("manasa");
		System.out.println("students"+s);
		System.out.println("size"+s.size());
		System.out.println("is Bhavya present"+s.contains("Bhavya"));
	}
}
