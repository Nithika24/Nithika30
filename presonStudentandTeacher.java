package Inheritence;
class Person8 {
    String name = "Niki";
    int age = 20;
}

class Student19 extends Person {
    int rollNo = 101;

    void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll No: " + rollNo);
    }
}

class Teacher extends Person {
    String subject = "Java";

    void display() {
        System.out.println("Teacher Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Subject: " + subject);
    }
}
public class presonStudentandTeacher {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student19 s = new Student19();
        Teacher t = new Teacher();

        s.display();
        t.display();
	}

}
