package string;

public class Stringimmutable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//String s="Programming";
		//s=s.concat("World");
		//System.out.println(s);
		//System.out.println(s.charAt(0));
		//System.out.println(s.substring(3));
		//System.out.println(s.substring(0,7));//start,end
		//System.out.println(s.indexOf('g'));the unknown character will has the index of -1.
		String s="java,python,c,sql";
		String arr[]=s.split(",");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
	}

}
