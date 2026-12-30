package inherithence;
class Animal3{
	void eat() {
		System.out.println("This animal eats");
	}
}
class Dog5 extends Animal3{
	void bark() {
		System.out.println("Dog barks");	
}
}
class Cat extends Animal3{
	void meow() {
		System.out.println("cat can meow");
	}
}
public class Hierarchicalinheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Dog5 d1=new Dog5();
        d1.eat();
        d1.bark();
        Cat c1=new Cat();
        c1.eat();
        c1.meow();
	}

}
