package Digit;

public class AmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          int n=153;
          int temp=n;
          int sum=0;
          while(n>0) {
        	  int digit=n%10;
        	  sum=sum+(int)Math.powExact(digit, 3);
        	  n=n/10;
          }
          if(temp==sum) {
        	  System.out.println("Amstrong number");
        	 
          }else {
        	  System.out.println("Not a Amstrong Number");
          }
	}

}
