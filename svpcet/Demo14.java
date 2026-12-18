package svpcet;
import java.util.*;
public class Demo14 {
public static void main(String[] args) {
	Map<Integer,String> s=new HashMap<>();
	s.put(101, "Bhavya");
	s.put(102, "keerthi");
	s.put(103,"Mounika");
	System.out.println(s.get(101));
	System.out.println(s.containsKey(102));
	System.out.println(s.containsValue("keerthi"));
	System.out.println(s.size());
	s.remove(101);
	System.out.println(s);
}
}
