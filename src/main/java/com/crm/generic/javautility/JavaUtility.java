package com.crm.generic.javautility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	/**
	 * @author Ashwani Verma
	 * This method is used to generate the random integer value.
	 * @return
	 */
	public int getRandomNmber() {
		Random random=new Random();
		int ranNum = random.nextInt(1000);
		return ranNum;
	}
	
	/**
	 * @author Ashwani Verma
	 * This method is used fetch the current date of the system.
	 * @return
	 */
	public String getSystemDate() {
		Date dateObj=new Date();
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		String date = sdf.format(dateObj);
		return date;
	}
	/**
	 * @author Ashwani Verma
	 * This is used to get the require data.
	 * @param days
	 * @return
	 */
	public String getRequiredDate(int days) {
		
		SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
		Calendar cal =Calendar.getInstance();
		cal.add(Calendar.DAY_OF_MONTH, days);
		String endDate = sim.format(cal.getTime());
		return endDate;
	}
	
	
}
