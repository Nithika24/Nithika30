package Array;

public class CalculateAveragemark {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks[] = {80, 65, 90, 30, 75, 50};

        int sum = 0;

        for(int i = 0; i < marks.length; i++) {
            sum = sum + marks[i];
        }

        double avg = (double) sum / marks.length;

        System.out.println("Average = " + avg);
	}

}
