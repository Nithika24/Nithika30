package array;
import java.util.*;
public class InputfromUser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n[]=new int[5];
		System.out.println("Enter 5 elements:");
		for(int i=0;i<n.length;i++) {
			n[i]=sc.nextInt();
			System.out.println(n[i]);
		}
	}

}
