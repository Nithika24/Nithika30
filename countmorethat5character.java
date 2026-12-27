package string;

public class countmorethat5character {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String arr[]= {"apple","banana","ice","mango"};
		int count=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i].length()>=5) {
				count++;
			}
		}
		System.out.println(count);
	}

}
