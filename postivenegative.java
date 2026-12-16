package basics;
import java.util.*;
public class postivenegative {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        if(n>0) {
        	System.out.println("Postive");
        }
        else if(n<0) {
        	System.out.println("Negative");
        	
        }
        else {
        	System.out.println("Zero");
        }
        sc.close();
	}

}
