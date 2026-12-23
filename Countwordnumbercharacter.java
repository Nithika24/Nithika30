package string;

public class Countwordnumbercharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int count=0;
		String s="Hello@123";
		int charCount=0;
		int digitCount=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(Character.isLetter(ch)) {
				charCount++;
			}else {
				digitCount++;
			}
		}
		System.out.println("Total Character:"+charCount);
		System.out.println("TotalNumber:"+digitCount);
	}

}
