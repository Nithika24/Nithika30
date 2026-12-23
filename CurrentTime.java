package string;
import java.time.*;
import java.time.format.DateTimeFormatter;
public class CurrentTime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LocalTime time=LocalTime.now();
		DateTimeFormatter f=DateTimeFormatter.ofPattern("hh:mm:ss a");
		System.out.println(time.format(f));
	}

}
