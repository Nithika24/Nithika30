package Inheritence;
class vehical{
	String brand;
	int speed;
	void start() {
		System.out.println("vehical started");
	}
}
class car extends vehical {
	char model;
	void displayCarDetails() {
		System.out.println("car is red in colour");
	}
}

public class vehicleandcar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		car c=new car();
		c.start();
		c.displayCarDetails();
	}

}
