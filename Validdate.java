package basics;
import java.util.*;
public class Validdate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc= new Scanner(System.in);
        int dd=sc.nextInt();
        int mm=sc.nextInt();
        int yyyy=sc.nextInt();
        int day=0;
        if(mm==1||mm==3||mm==5||mm==7||mm==9||mm==11) {
        	day=31;
        }
        else if(mm==4||mm==6||mm==8||mm==10||mm==12) {
        	day=30;
        }
        else if(mm==2) {
        	if(yyyy%4==0 && yyyy%100!=0) {
        		day=29;
        	}else {
        		day=28;
        	}
        }
        if(yyyy>0 && mm>=1 &&mm<=12 && dd>=1 && dd<=day) {
        	System.out.println("Valid date");
        }else {
        	System.out.println("Invalid date");
        }
        sc.close();
	}

}
