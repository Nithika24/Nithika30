package string;
import java.util.Scanner;
import java.util.regex.*;
public class Validatethepassword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Passsword");
		String password=sc.nextLine();
		if(password.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#&%$^+=!_-]).{8,}")){
			System.out.println("Valid email number");
		}else {
			System.out.println("invalid");
		}
	}
}