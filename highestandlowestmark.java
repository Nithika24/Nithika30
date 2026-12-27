package Array;

public class highestandlowestmark {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks[] = {80, 65, 90, 30, 75, 50};

        int max = marks[0];
        int min = marks[0];

        for(int i = 1; i < marks.length; i++) {

            if(marks[i] > max) {
                max = marks[i];
            }

            if(marks[i] < min) {
                min = marks[i];
            }
        }

        System.out.println("Highest = " + max);
        System.out.println("Lowest = " + min);
	}

}
