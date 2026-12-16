package Digit;

public class Palindromnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
             int n=121;
             int temp=n;
             int rev=0;
             while(n>0) {
            	 int digit=n%20;
            	 rev=rev*10+digit;
            	 n=n/10;
             }
             if(temp==rev) {
            	 System.out.println("Palindrom");
          
             }else {
            	 System.out.println("Not plaidrom");
             }
	}

}
