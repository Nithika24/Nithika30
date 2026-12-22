package string;
import java.util.regex.*;
public class ReducerExpression {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Hello123";
		Pattern p=Pattern.compile("[0-9]+");//storing
		Matcher m=p.matcher(s);//searching
		if(m.find()) {// its check the inside the string
			System.out.println("NUmber found:"+m.group());
		}
	}

}
