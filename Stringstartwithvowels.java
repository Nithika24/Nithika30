package string;
import java.util.*;
public class Stringstartwithvowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String arr[]= {"apple","ice","banana"};
		int count=0;
		for(int i=0;i<arr.length;i++) {
		 char ch=arr[i].charAt(0);
		 if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
			 count++;
		
		 }
			
		}
		System.out.print(count);
	}

}
