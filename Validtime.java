package basics;
import java.util.*;
public class Validtime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     Scanner sc=new Scanner(System.in);
     int hh=sc.nextInt();
     int mm=sc.nextInt();
     if(hh>=0 && hh<=23 && mm>=0 && mm<=59) {
    	 System.out.println("Valid time");
     }else {
    	 System.out.println("Invalid time");
     }
     sc.close();
	}

}
