package com.kenscorp.model;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

public class ReportCriteriaForm {

	private String tin;
	private Integer month;
	private Integer year;

	private Map<String,String> tinList = new HashMap<String,String>();
	private Hashtable<String,String> monthList = new Hashtable<String,String>();
	
	public ReportCriteriaForm() {
		super();
	}

	public String getTin() {
		return tin;
	}

	public void setTin(String tin) {
		this.tin = tin;
	}

	public Integer getMonth() {
		return month;
	}

	public void setMonth(Integer month) {
		this.month = month;
	}

	public Integer getYear() {
		return year;
	}

	public void setYear(Integer year) {
		this.year = year;
	}

	public Hashtable<String, String> getMonthList() {
		return monthList;
	}

	public void setMonthList(Hashtable<String, String> monthList) {
		this.monthList = monthList;
	}

	public Map<String, String> getTinList() {
		return tinList;
	}

	public void setTinList(Map<String, String> tinList) {
		this.tinList = tinList;
	}
	
}
