package string;
import java.util.*;
public class ConvertVoweltodoller {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Hello";
		String result=s.replaceAll("[aeiouAEIOU]","\\$");
		System.out.println(result);
	}

}
