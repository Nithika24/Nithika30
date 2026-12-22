package string;
import java.util.regex.*;
public class RemovespeicalCharater {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			String s="Hello@123#Java!";
			String result=s.replaceAll("[^a-zA-Z0-9]","");
			System.out.println(result);
	}

}
