package string;
import java.util.*;
import java.util.regex.*;
public class Removealphabets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s="hellojava1234";
		String result= s.replaceAll("[0-9]"," ");
		System.out.println(result);
}
}