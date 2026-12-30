package inherithence;

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Employee extends Person {
    int employeeid;
    double salary;

    Employee(String name, int age, int employeeid, double salary) {
        super(name, age);
        this.employeeid = employeeid;
        this.salary = salary;
    }
}

class Manager extends Employee {
    String Department;

    Manager(String name, int age, int employeeid, double salary, String Department) {
        super(name, age, employeeid, salary);
        this.Department = Department;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Employeeid: " + employeeid);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + Department);
    }
}

public class realtimeinheritance {
    public static void main(String[] args) {
        Manager m = new Manager("Nithika", 19, 987, 1000000, "cse");
        m.display();
    }
}
