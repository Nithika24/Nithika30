package array;
import java.util.*;
public class matrixisequal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			Scanner sc=new Scanner(System.in);
			int a[][]= {{1,2},{3,4}};
			int b[][]= {{1,3},{2,4},{5,6}};
			boolean equal=false;
			for(int i=0;i<a.length;i++) {
				for(int j=0;j<b.length;j++) {
					if(a[i][j]==b[i][j]) {
						equal=true;
						break;
					}
				}
				
			}
			if(equal) {
				System.out.println("Equal");
			}
			
	}

}
