package Array;

public class ascendingorder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks[] = {80, 65, 90, 30, 75, 50};

        for(int i = 0; i < marks.length; i++) {

            for(int j = i + 1; j < marks.length; j++) {

                if(marks[i] > marks[j]) {
                    int temp = marks[i];
                    marks[i] = marks[j];
                    marks[j] = temp;
                }
            }
        }

        for(int i = 0; i < marks.length; i++) {
            System.out.print(marks[i] + " ");
        }
	}

}
