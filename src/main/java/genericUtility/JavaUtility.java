package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Random;

/**
 * this JavaUtility class used to get methods present in java library
 */
public class JavaUtility {

		/**
		 * this generic method used to return the calendar details
		 * @param pattern
		 * @return
		 */
		public String getCalendarDetails(String pattern) {
			Calendar cal = Calendar.getInstance();
			SimpleDateFormat sdf = new SimpleDateFormat(pattern);
			return sdf.format(cal.getTime());
		}
		
		/**
		 * this method returns the random number
		 * @param bound
		 * @return
		 */
		
		public int generateRandom(int bound)
		{
			Random r = new Random();
			return r.nextInt(bound);
		}
	}

