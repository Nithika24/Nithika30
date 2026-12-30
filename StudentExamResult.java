package Inheritence;

class Student5 {
    String name;
    int rollNo;

    Student5(String n, int r) {
        name = n;
        rollNo = r;
    }
}

class Exam extends Student5 {
    int mark1, mark2, mark3;

    Exam(String n, int r, int m1, int m2, int m3) {
        super(n, r);
        mark1 = m1;
        mark2 = m2;
        mark3 = m3;
    }
}

class Result extends Exam {

    Result(String n, int r, int m1, int m2, int m3) {
        super(n, r, m1, m2, m3);
    }

    void display() {
        int total = mark1 + mark2 + mark3;
        double average = total / 3.0;

        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
    }
}

public class StudentExamResult {
    public static void main(String[] args) {
        Result obj = new Result("Niki", 101, 80, 90, 70);
        obj.display();
    }
}
