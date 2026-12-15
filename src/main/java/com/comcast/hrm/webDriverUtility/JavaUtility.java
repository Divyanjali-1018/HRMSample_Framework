package com.comcast.hrm.webDriverUtility;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Random;

public class JavaUtility {
	
	public int getRandomNumber() {
		Random rand=new Random();
		int num = rand.nextInt(3000);
		return num;
	}
	public String getSystemDate() {
	    DateTimeFormatter formatter =
	            DateTimeFormatter.ofPattern("yyyy-MM-dd_h-mm a",Locale.ENGLISH);

	    return LocalDateTime.now().format(formatter);
	}
}
