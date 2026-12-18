package svpcet;
public class Student {
String name;
String clg;
int age;
Student (String name,String clg,int age){
	this.name=name;
	this.clg=clg;
	this.age=age;
}
void display() {
	System.out.println(name);
	System.out.println(clg);
	System.out.println(age);
}
public static void main(String[] args) {
	Student s=new Student("Bhavya","svpp",19);
	s.display();
	Student s1=new Student("Akhilesh","svpp",20);
    s1.display();
}
}
