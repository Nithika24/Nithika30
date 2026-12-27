package string;

public class convertUpperCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String arr[]= {"apple","orange","banana"};
		for(int i=0;i<arr.length;i++) {
			arr[i]=arr[i].toUpperCase();
		}
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
	}

}
