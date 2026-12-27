package Array;

public class percentageofmarkabove75 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks[] = {80, 65, 90, 30, 75, 50};

        int count = 0;

        for(int i = 0; i < marks.length; i++) {

            if(marks[i] > 75) {
                count++;
            }
        }

        double percentage = (double) count / marks.length * 100;

        System.out.println("Percentage = " + percentage);
	}

}
