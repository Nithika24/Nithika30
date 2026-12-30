package inherithence;
class Animal6{
	void eat() {
		System.out.println("This animal eats");
	}
}
class Dog6 extends Animal6{
	void bark() {
		System.out.println("Dog bark");
	}
}
class Cat4 extends Animal6{
	void meow() {
		System.out.println("Cat can meow");
	}
}
class Puppy1 extends Dog5{
	void weep() {
		System.out.println("puppy weeps");
	}
}
public class HybridClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Puppy1 p1=new Puppy1();
		p1.eat();
        p1.bark();
        p1.weep();
        Cat4 c4=new Cat4();
        c4.eat();
        c4.meow();

	}

}
