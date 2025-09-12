package hardcoding;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class dd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Date d = new Date();
		SimpleDateFormat sim=new SimpleDateFormat("dd-MM-yyyy");
	String curr = sim.format(d);
		System.out.println(curr);
		Calendar cal = sim.getCalendar();
	    cal.add(cal.DAY_OF_MONTH,30);
		String reg = sim.format(cal.getTime());
		System.out.println(reg);

}
}
