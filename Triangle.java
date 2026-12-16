package basics;
import java.util.*;
public class Triangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        if( a>0 && b>0 && c>0 && a+b>c && b+c>a && a+c>b) {
        	System.out.println("Triangle is possible");
        	
        }else {
        	System.out.println("Triangle is not possible");
        }
        sc.close();
        
	}

}
