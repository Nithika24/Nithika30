package string;

public class Checkwhetheritcontainsnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "12345java";
		boolean isOnlyNumbers = !str.isEmpty(); 

		for (int i = 0; i < str.length(); i++) {
		    if (!Character.isDigit(str.charAt(i))) {
		        isOnlyNumbers = false;
		        break;
		    }
		}
		System.out.println(isOnlyNumbers);
	}

}
