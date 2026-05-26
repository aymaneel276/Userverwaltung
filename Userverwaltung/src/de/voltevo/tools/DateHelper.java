package de.voltevo.tools;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateHelper {
	public static final String PATTERN_YYYY_MM_DD_HH_MM_SS =  "yyyy-MM-dd HH:mm:ss";
	
	
	public static Timestamp formatToSQLTimestamp(LocalDate localDate, String pattern) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
		return java.sql.Timestamp.valueOf(localDate.format(formatter));
	}
	
	

}
