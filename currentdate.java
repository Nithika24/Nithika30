package daytime;
import java.time.*;
import java.time.format.*;
public class currentdate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LocalDate date=LocalDate.now();
		DateTimeFormatter f=DateTimeFormatter.ofPattern("dd-MMM-yyyy");
		System.out.println(date.format(f));
		
	}

}
