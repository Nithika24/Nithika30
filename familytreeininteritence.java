package Inheritence;
class Grandfather {
    int house = 1;

    void displayHouse() {
        System.out.println("House: " + house);
    }
}

class Father extends Grandfather {
    int car = 1;

    void displayCar() {
        System.out.println("Car: " + car);
    }
}

class Son extends Father {
    int bike = 1;

    void displayBike() {
        System.out.println("Bike: " + bike);
    }
}
public class familytreeininteritence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Son s = new Son();

        s.displayHouse();
        s.displayCar();
        s.displayBike();
	}

}




