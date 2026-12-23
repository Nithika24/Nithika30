package daytime;
import java.time.*;
import java.time.format.*;
public class Dateandtime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LocalDateTime date=LocalDateTime.now();
	
		DateTimeFormatter f=DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm:ss");
	
		System.out.println(date.format(f));
		
	}

}
