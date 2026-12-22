package string;

public class Checkwhetheralphabets {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Hello@123#java";
		boolean isOnlyAlphabets=!s.isEmpty();
		for(int i=0;i<s.length();i++) {
			if(!Character.isLetter(s.charAt(i))) {
			isOnlyAlphabets=false;
			break;
		}
		System.out.println(isOnlyAlphabets);
	}
	}
}
