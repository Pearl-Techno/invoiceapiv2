package com.kenscorp.common;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Utils {

	private static SimpleDateFormat inSdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
	
	private static SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
	
	private static SimpleDateFormat sdfT = new SimpleDateFormat("dd MMM yyyy HH:mm:ss");
	
	public static String formatDate(Date dt) {
		return sdf.format(dt);
	}
	
	public static String formatDate(String dt) {
		if(dt!=null){
			try {
				return sdf.format(inSdf.parse(dt));
			} catch (ParseException e) {
				e.printStackTrace();
				return dt;
			}
		}else{
			return dt;
		}
	}
	
	public static String formatDateTime(String dt) {
		if(dt!=null){
			try {
				return sdfT.format(inSdf.parse(dt));
			} catch (ParseException e) {
				e.printStackTrace();
				return dt;
			}
		}else{
			return dt;
		}
	}
}
