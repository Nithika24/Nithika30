package string;

public class particularString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String arr[]= {"apple","banana","orange"};
		String target="ice"; 
		boolean found=false;
		for(int i=0;i<arr.length;i++) {
			if(arr[i].equals(target)) {
				found=true;
				break;
			}
		}
		if(found) {
			System.out.println("String found");
		}else {
			System.out.println("Not found");
		}
	}

}
