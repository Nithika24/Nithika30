package string;

public class CountPalindromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String arr[]= {"madam","apple","level"};
		int count=0;
		for(int i=0;i<arr.length;i++) {
			String rev="";
			for(int j=arr[i].length()-1;j>=0;j--) {
				rev=rev+arr[i].charAt(j);
			}
			if(arr[i].equals(rev)) {
				count++;
			}
		}
		System.out.println(count);
	}
	

}
