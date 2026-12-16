package Digit;
import java.util.*;
public class Countnumberofdigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int n=12345;
       int count=0;
       while(n>0) {
    	   count++;
    	   n=n/10;
       }
       System.out.println(count);
	}

}
