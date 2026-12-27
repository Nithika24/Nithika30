package string;

public class frequencyofeachString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String arr[] = {"apple", "banana", "apple", "kiwi", "banana"};

        for(int i = 0; i < arr.length; i++) {

            boolean found = false;

            for(int k = 0; k < i; k++) {
                if(arr[i].equals(arr[k])) {
                    found = true;
                    break;
                }
            }

            if(!found) {
                int count = 0;

                for(int j = 0; j < arr.length; j++) {
                    if(arr[i].equals(arr[j])) {
                        count++;
                    }
                }

                System.out.println(arr[i] + " = " + count);
            }
        }
	}

}
