package inherithence;
class Animal1{
	void eat() {
		System.out.println("Eating");
	}
}
class Dog2 extends Animal{
	void bark() {
		System.out.println("Dog barks");
	}
 	
}
class Puppy extends Dog{
	void weep() {
		System.out.println("puppy weeps");
	}
	
}
public class Mulitilevelinheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Puppy p=new Puppy();
		p.eat();
        p.bark();
        p.weep();
	}

}
