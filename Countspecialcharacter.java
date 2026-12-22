package string;

public class Countspecialcharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Hello@Java#2026!";
		int specialCount = 0;

		for (int i = 0; i < str.length(); i++) {
		    char ch = str.charAt(i);
		    if (!Character.isLetter(ch) && !Character.isDigit(ch) && !Character.isWhitespace(ch)) {
		        specialCount++;
		    }
		}
		System.out.println(specialCount);
	}

}
