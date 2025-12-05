package com.kenscorp.model;

public class ProvisionalVAT {

	private String monthYear;
	private double totalSalesAmt;
	private double totalOutputTax;
	private double totalPurchaseAmt;
	private double totalInputTax;
	
	public ProvisionalVAT(String monthYear, double totalSalesAmt,
			double totalOutputTax, double totalPurchaseAmt, double totalInputTax) {
		super();
		this.monthYear = monthYear;
		this.totalSalesAmt = totalSalesAmt;
		this.totalOutputTax = totalOutputTax;
		this.totalPurchaseAmt = totalPurchaseAmt;
		this.totalInputTax = totalInputTax;
	}
	
	public String getMonthYear() {
		return monthYear;
	}

	public void setMonthYear(String monthYear) {
		this.monthYear = monthYear;
	}

	public double getTotalSalesAmt() {
		return totalSalesAmt;
	}

	public void setTotalSalesAmt(double totalSalesAmt) {
		this.totalSalesAmt = totalSalesAmt;
	}

	public double getTotalOutputTax() {
		return totalOutputTax;
	}

	public void setTotalOutputTax(double totalOutputTax) {
		this.totalOutputTax = totalOutputTax;
	}

	public double getTotalPurchaseAmt() {
		return totalPurchaseAmt;
	}

	public void setTotalPurchaseAmt(double totalPurchaseAmt) {
		this.totalPurchaseAmt = totalPurchaseAmt;
	}

	public double getTotalInputTax() {
		return totalInputTax;
	}

	public void setTotalInputTax(double totalInputTax) {
		this.totalInputTax = totalInputTax;
	}
	
	public String getInvoiceUrl(String tin){
		StringBuffer sb = new StringBuffer();
		sb.append("./provisionalInvoiceReport?tin=");
		sb.append(tin);
		sb.append("&mnt=");
		sb.append(monthYear.substring(monthYear.indexOf("-")+1));
		sb.append("&yr=");
		sb.append(monthYear.substring(0,monthYear.indexOf("-")));
		return sb.toString();
	}
	
	public String getPurchaseUrl(String tin){
		StringBuffer sb = new StringBuffer();
		sb.append("./provisionalPurchaseReport?tin=");
		sb.append(tin);
		sb.append("&mnt=");
		sb.append(monthYear.substring(monthYear.indexOf("-")+1));
		sb.append("&yr=");
		sb.append(monthYear.substring(0,monthYear.indexOf("-")));
		return sb.toString();
	}
	
}
