package basics;
import java.util.*;
public class Leapyear {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Scanner sc=new Scanner(System.in);
      int a=sc.nextInt();
      if(a%4==0 && a%100!=0) {
    	  System.out.println("leap year" +a);
      }else {
    	  System.out.println("Not leap year" +a);
      }
      sc.close();
	}

}
