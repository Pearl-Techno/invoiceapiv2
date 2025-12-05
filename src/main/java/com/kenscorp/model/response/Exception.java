package com.kenscorp.model.response;

import java.io.Serializable;

public class Exception implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 9L;
	
	private String errorCode;
	private String errorDescription;
	private String invoiceNumber;
	
	
	public Exception() {
		super();
		errorCode="";
		errorDescription="";
		invoiceNumber="";
	}
	
	public String getErrorCode() {
		return errorCode;
	}
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}
	public String getErrorDescription() {
		return errorDescription;
	}
	public void setErrorDescription(String errorDescription) {
		this.errorDescription = errorDescription;
	}
	public String getInvoiceNumber() {
		return invoiceNumber;
	}
	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}
	
}
