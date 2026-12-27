package string;
import java.util.*;
public class Stringendwithparticularcharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String arr[]= {"apple","ice","banana"};
		
		int count=0;
		for(int i=0;i<arr.length;i++) {
		if(arr[i].endsWith("a")) {
			count++;
		}
			
		}
		System.out.println(count);
	}

}
