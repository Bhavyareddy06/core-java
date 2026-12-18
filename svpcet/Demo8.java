package svpcet;
abstract class Wild{
	 abstract void sound();
		 void eat() {
		System.out.println("animal is eating");
	}
}
class Fox extends Wild{
	//@override
	void sound() {
		System.out.println("fox barks");
	}
}
 class Fish extends Wild{
	//@override
	void sound() {
		System.out.println("fish swim");
	}
}
public class Demo8 {
	public static void main(String[] args) {
		Fox a=new Fox();
		a.sound();
		Fish c=new Fish();
		c.sound();
	}
}

