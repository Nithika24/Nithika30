package loops;
import java.util.*;
public class hallowsquarepattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			Scanner sc=new Scanner(System.in);
			int n=sc.nextInt();
			for(int i=0;i<=n;i++) {
				for(int j=0;j<=n;j++) {
					if(i==1||i==n||j==1||j==n) {
						System.out.print("* ");
					}else {
						System.out.print(" ");
					}
				}
				System.out.println();
			}
	}

}
