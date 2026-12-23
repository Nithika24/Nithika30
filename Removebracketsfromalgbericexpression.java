package string;
import java.util.*;
import java.util.regex.*;
public class Removebracketsfromalgbericexpression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter an expression");
		String s=sc.nextLine();
		String result=s.replaceAll("[{}()\\[\\]]","");
		System.out.println("Result:"+result);
	}

}
