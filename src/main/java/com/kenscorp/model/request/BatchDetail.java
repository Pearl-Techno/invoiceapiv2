package com.kenscorp.model.request;

import java.io.Serializable;
import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BatchDetail implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 3L;
	
	long id;
	ArrayList<Invoice> invoices;
	
	public BatchDetail() {
		super();
	}

	public BatchDetail(ArrayList<Invoice> invoices) {
		super();
		this.invoices = invoices;
	}
	
	public BatchDetail(long id, ArrayList<Invoice> invoices) {
		this(invoices);
		this.id = id;		
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	@JsonProperty("INVOICE")
	public ArrayList<Invoice> getInvoices() {
		return invoices;
	}

	public void setInvoices(ArrayList<Invoice> invoices) {
		this.invoices = invoices;
	}		
	
	
}