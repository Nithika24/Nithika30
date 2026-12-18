package array;
import java.util.*;
public class Countevenorodd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {2,5,7,8,4,6,9};
		int counteven=0;
		int countodd=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				counteven++;
			}else {
				countodd++;
			}
		}
		System.out.println(counteven);
		System.out.println(countodd);
	}

}
