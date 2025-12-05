package com.kenscorp.model.response;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Result implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 9L;
	private int responseCode;
	private String message;
	private String status;
	private HandshakingDetail handshakingDetail;
	private InvalidDataException invalidDataException;
	
	
	public Result() {
		super();
		responseCode=0;
		message="";
		status="";
		//handshakingDetail = new HandshakingDetail();
		//invalidDataException = new InvalidDataException();
	}
	
	@JsonProperty("ResponseCode")
	public int getResponseCode() {
		return responseCode;
	}
	public void setResponseCode(int responseCode) {
		this.responseCode = responseCode;
	}
	
	@JsonProperty("Message")
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	@JsonProperty("Status")
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	//@JsonIgnore //changed on 8 July 2018
	@JsonProperty("HandshakingDetails")
	public HandshakingDetail getHandshakingDetail() {
		return handshakingDetail;
	}
	public void setHandshakingDetail(HandshakingDetail handshakingDetail) {
		this.handshakingDetail = handshakingDetail;
	}
	@JsonIgnore
	public InvalidDataException getInvalidDataException() {
		return invalidDataException;
	}
	public void setInvalidDataException(InvalidDataException invalidDataException) {
		this.invalidDataException = invalidDataException;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
}
