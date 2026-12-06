package LocalDate;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.util.Calendar;
import java.util.Date;

public class LocalDate07 {

	public static void main(String[] args) {
		
		
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
		
		Date d = Date.from(Instant.parse("2026-08-22T15:42:07Z"));
		
		System.out.println(sdf.format(d));
		
		Calendar cal = Calendar.getInstance();
		cal.setTime(d);
		int minutes = cal.get(Calendar.MINUTE);
		int mouth = 1 + cal.get(Calendar.MONTH);
		
		System.out.println("Minutes : " + minutes);
		System.out.println("Mouth : " + mouth);
		
	}

}
