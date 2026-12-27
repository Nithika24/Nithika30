package string;

public class DulpicateString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String arr[]= {"apple","banana","apple","banana","ice"};
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i].equals(arr[j])) {
					System.out.println(arr[i]);
				}
			}
		}
	}

}
