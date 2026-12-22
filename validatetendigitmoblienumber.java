package string;
import java.util.*;
public class validatetendigitmoblienumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter mobile Number");
		String mobile=sc.nextLine();
		if(mobile.matches("[0-9]{10}")){
			System.out.println("Valid mobile number");
		}else {
			System.out.println("invalid");
		}
	}

}
