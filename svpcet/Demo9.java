package svpcet;
interface keerthi{
	void sound();
	void eat();
}
class  Tiger implements keerthi{
	public void sound() {
		System.out.println("Tiger barks");
	}
	public void eat() {
		System.out.println("Tiger eats biryani");
	}
}
public class Demo9 {
	public static void main(String[] args) {
		Tiger d=new Tiger();
		d.sound();
		d.eat();
	}
}
