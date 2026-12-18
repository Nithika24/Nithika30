package array;
import java.util.*;
public class ProductofArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			int arr[]= {10,20,30,40,50};			
			int product=arr[0];
			for(int i=1;i<arr.length;i++) {
				product=product*arr[i];
			}
			System.out.println(product);
	}

}
