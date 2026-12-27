package Array;

public class Secondhighestmark {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks[] = {80, 65, 90, 30, 75, 50};

        int max = marks[0];
        int second = marks[0];

        for(int i = 0; i < marks.length; i++) {

            if(marks[i] > max) {
                second = max;
                max = marks[i];
            }
            else if(marks[i] > second && marks[i] != max) {
                second = marks[i];
            }
        }
        System.out.println(second);
	}

}
