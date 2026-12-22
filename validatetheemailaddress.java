package string;
import java.util.*;
public class validatetheemailaddress {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Email Address");
		String email=sc.nextLine();
		if(email.matches("[a-zA-z0-9]+@[a-zA-Z0-9]+\\.[a-zA-z]{2,}")){
			System.out.println("Valid email number");
		}else {
			System.out.println("invalid");
		}
	}

}
