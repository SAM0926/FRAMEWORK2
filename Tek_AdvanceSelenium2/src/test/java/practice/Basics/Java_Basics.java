package practice.Basics;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;



public class Java_Basics {

	public static void main(String[] args) {
		Date date = new Date();
		System.out.println(date.toString());
		 SimpleDateFormat sim  = new SimpleDateFormat("yyyy-MM-dd");
		 String startDate = sim.format(date);
		 System.out.println(startDate);
		 Calendar cal = sim.getCalendar();
		 cal.add(Calendar.DAY_OF_MONTH, 30);
		 String endDate = sim.format(cal.getTime());
		 System.out.println(endDate);
		 
		

	}

}
