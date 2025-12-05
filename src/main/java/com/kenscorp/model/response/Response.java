package com.kenscorp.model.response;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Response implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 9L;
	
	public static final int OKSuccessfullyReceivedInvoiceData = 60000; //Successfully Received Invoice Data
	public static final int NOKXMLSyntaxError = 60001;
	public static final int NOKDataValidationError = 60002;
	public static final int NOKHashCodeValidationFailed = 60003;
	public static final int NOKMiddlewareSerialNumberIsInvalid = 60004;
	public static final int OK_SuccessfullyPaired = 60005;
	
	public static final String OK = "OK";
	public static final String NOK = "NOK";
	private Result result;
	
	
	public Response() {
		super();
		result = new Result();
	}

	@JsonProperty("RESULT")
	public Result getResult() {
		return result;
	}

	public void setResult(Result result) {
		this.result = result;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
	
}
