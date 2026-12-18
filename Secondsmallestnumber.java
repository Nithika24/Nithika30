package array;
import java.util.*;
public class Secondsmallestnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {10,20,30,50,40};
		int min=arr[0];
		int second=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>min) {
				second=min;
				min=arr[i];
				
			}else if(arr[i]>second && arr[i]!=min) {
				second=arr[i];
			}
		
		}
		System.out.println(second);
	}

}
