package svpcet;
class Cal {
    void add(int a) {
        System.out.println(a);
    }
    void add(double a, double b) {
        System.out.println(a + b);
    }
    void add(float a, float b, float c) {
        System.out.println(a + b + c);
    }
}
public class Demo6 {
    public static void main(String[] args) {
        Cal a = new Cal();
        a.add(10);
        a.add(1.0, 2.3);
        a.add(1.2f, 3.4f, 5.0f);
    }
}