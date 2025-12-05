package com.kenscorp.model.request;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BatchHeader implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 4L;
	
	long id;
    String dateOfTransmission; //": "2017-12-01T18:08:10",
    String dateOfTransaction;//": "2017-12-01",
    String numberOfLastInvoiceSent;
    String pinOfSupplier; //PINOfSupplier
    String middlewareSerialNumber;
    Integer numberOfInvoiceRecords;
	
    public BatchHeader() {
		super();
	}
	
    public BatchHeader(String dateOfTransmission,
			String dateOfTransaction, String numberOfLastInvoiceSent,
			String pinOfSupplier, String middlewareSerialNumber,
			Integer numberOfInvoiceRecords) {
		super();
		this.dateOfTransmission = dateOfTransmission;
		this.dateOfTransaction = dateOfTransaction;
		this.numberOfLastInvoiceSent = numberOfLastInvoiceSent;
		this.pinOfSupplier = pinOfSupplier;
		this.middlewareSerialNumber = middlewareSerialNumber;
		this.numberOfInvoiceRecords = numberOfInvoiceRecords;
	}
    
    public BatchHeader(long id, String dateOfTransmission,
			String dateOfTransaction, String numberOfLastInvoiceSent,
			String pinOfSupplier, String middlewareSerialNumber,
			Integer numberOfInvoiceRecords) {
		this(dateOfTransmission, dateOfTransaction, numberOfLastInvoiceSent,
				pinOfSupplier, middlewareSerialNumber,numberOfInvoiceRecords);
		this.id = id;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	@JsonProperty("DateOfTransmission")
	public String getDateOfTransmission() {
		return dateOfTransmission;
	}

	public void setDateOfTransmission(String dateOfTransmission) {
		this.dateOfTransmission = dateOfTransmission;
	}

	@JsonProperty("DateOfTransaction")
	public String getDateOfTransaction() {
		return dateOfTransaction;
	}

	public void setDateOfTransaction(String dateOfTransaction) {
		this.dateOfTransaction = dateOfTransaction;
	}

	@JsonProperty("NumberOfLastInvoiceSent")
	public String getNumberOfLastInvoiceSent() {
		return numberOfLastInvoiceSent;
	}

	public void setNumberOfLastInvoiceSent(String numberOfLastInvoiceSent) {
		this.numberOfLastInvoiceSent = numberOfLastInvoiceSent;
	}

	@JsonProperty("PINOfSupplier")
	public String getPinOfSupplier() {
		return pinOfSupplier;
	}

	public void setPinOfSupplier(String pinOfSupplier) {
		this.pinOfSupplier = pinOfSupplier;
	}

	@JsonProperty("MiddlewareSerialNumber")
	public String getMiddlewareSerialNumber() {
		return middlewareSerialNumber;
	}

	public void setMiddlewareSerialNumber(String middlewareSerialNumber) {
		this.middlewareSerialNumber = middlewareSerialNumber;
	}

	@JsonProperty("NumberOfInvoiceRecords")
	public Integer getNumberOfInvoiceRecords() {
		return numberOfInvoiceRecords;
	}

	public void setNumberOfInvoiceRecords(Integer numberOfInvoiceRecords) {
		this.numberOfInvoiceRecords = numberOfInvoiceRecords;
	}
			
	
}