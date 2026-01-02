package com.inei.gob.model.util;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Fecha {
	
	public static void main(String arg[]){
		
	///	System.out.println(new Fecha().doAfterDate("03"));
		
	}
	
	

	public static String getYear() {

		return getFecha().substring(6, 10);

	}

	public static String getMonth() {

		return getFecha().substring(3, 5);

	}

	public static String getDay() {

		return getFecha().substring(0, 2);

	}

	private static String getFecha() {

		Date fecha = new Date();
		SimpleDateFormat formato = new SimpleDateFormat("dd-MM-yyyy");
		return formato.format(fecha);

	}
	
	
	
	

	public static String getNomMes(int mes) {

		String nomMes = null;

		switch (mes) {
		case 1:
			nomMes = "Enero";
			break;
		case 2:
			nomMes = "Febrero";
			break;
		case 3:
			nomMes = "Marzo";
			break;
		case 4:
			nomMes = "Abril";
			break;
		case 5:
			nomMes = "Mayo";
			break;
		case 6:
			nomMes = "Junio";
			break;
		case 7:
			nomMes = "Julio";
			break;
		case 8:
			nomMes = "Agosto";
			break;
		case 9:
			nomMes = "Setiembre";
			break;
		case 10:
			nomMes = "Octubre";
			break;
		case 11:
			nomMes = "Noviembre";
			break;
		case 12:
			nomMes = "Diciembre";
			break;
		default:
			break;
		}
		return nomMes;
	}

	public String doAfterDate(String month) {

		String date = "";
		int year;
		String afterMonth;

		if (month.equals("01")) {

			afterMonth = "11";
			year = Integer.valueOf(getYear()) - 1;
			date = String.valueOf(year) + afterMonth + "01";

		} else if (month.equals("02")) {

			afterMonth = "12";
			year = Integer.valueOf(getYear()) - 1;
			date = String.valueOf(year) + afterMonth + "01";

		} else {

			afterMonth = ("00"+String.valueOf(Integer.valueOf(getMonth()) - 2)).substring(
					("00" + String.valueOf(Integer.valueOf(getMonth()) - 2)).length() - 2,
					("00" + String.valueOf(Integer.valueOf(getMonth()) - 2)).length());

			
			
			
			
			date = Integer.valueOf(getYear()) + afterMonth + "01";

		}

		return date;

	}
	
	
	

//	public static Date getUltimoDiaDelMes() {
//
//		Calendar cal = Calendar.getInstance();
//
//		cal.set(cal.get(Calendar.YEAR-2),
//
//		cal.get(Calendar.MONTH-2),
//
//		cal.getActualMaximum(Calendar.DAY_OF_MONTH),
//
//		cal.getMaximum(Calendar.HOUR_OF_DAY),
//
//		cal.getMaximum(Calendar.MINUTE),
//
//		cal.getMaximum(Calendar.SECOND));
//
//		return cal.getTime();
//
//	}

}
