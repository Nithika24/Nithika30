package array;
import java.util.*;
public class Leedcode1480 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int arr[]= {1,2,3,4,5};
		for(int i=1;i<arr.length;i++) {
			arr[i]=arr[i]+arr[i-1];
			System.out.print(arr[i]+" ");
		}
		System.out.println();
		
	}

}
