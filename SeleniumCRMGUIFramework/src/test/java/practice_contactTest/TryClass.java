package practice_contactTest;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;


public class TryClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Date dateobj = new Date();
		SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");
		String startdate = sim.format(dateobj);
		System.out.println("s:" + startdate);
		Calendar cal = sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, 30);
		String enddate = sim.format(cal.getTime());
		System.out.println("Cal:" + enddate);
	}

}

