package array;
import java.util.*;
public class InverseMatirx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double a=1,b=2;
		double c=3,d=4;
		double determinant=(a*b)-(b*c);
		if(determinant==0) {
			System.out.println("Inverse does not exist:");
			
		}else {
			System.out.println("Inverse Matrix");
			System.out.println(d/determinant+" "+(-b/determinant));
			System.out.println(-c/determinant+" "+(a/determinant));
		}
	}

}
