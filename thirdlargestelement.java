package array;
import java.util.*;
public class thirdlargestelement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {10,20,30,50,40};
		int max=arr[0];
		int second=arr[0];
		int third=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>max) {
				third=second;
				second=max;
				max=arr[i];
			}else if(arr[i]>second) {
			   third=second;
			   second=arr[i];
					   
			}else if(arr[i]>third) {
				third=arr[i];
			}
		}
		System.out.println(third);
	}

}
