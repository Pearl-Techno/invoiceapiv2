package com.kenscorp.model.response;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

public class HandshakingDetail implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 9L;
	
	@JsonProperty("PINOfSupplier")
	private String pinOfSupplier;
	@JsonProperty("NameOfSupplier")
	private String nameOfSupplier;
	@JsonProperty("DeviceNumber")
	private String deviceNumber;
	@JsonProperty("ProductionKey")
	private String productionKey;//added on 8 July 2018
	
	
	public HandshakingDetail() {
		super();
		pinOfSupplier="";
		nameOfSupplier=""; 
		deviceNumber="";
		productionKey="MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCWNNfnO7fCe4Q0prmIKDluLAFYfdWnGpWfh8yxNltz1HfNC4M49/TyLxX3ZlqRTh65iis9LWrEkbUL+1JQ2k9OMMSWb9LIOefHGtdpAD9otYGmmtezNC3XgEtoMT6BIkIda2983uQOAz+PGDZ/HqWm6pTKIwisJtswYZFdtxgJWQIDAQAB";
	}
	public String getPinOfSupplier() {
		return pinOfSupplier;
	}
	public void setPinOfSupplier(String pinOfSupplier) {
		this.pinOfSupplier = pinOfSupplier;
	}
	public String getNameOfSupplier() {
		return nameOfSupplier;
	}
	public void setNameOfSupplier(String nameOfSupplier) {
		this.nameOfSupplier = nameOfSupplier;
	}
	public String getDeviceNumber() {
		return deviceNumber;
	}
	public void setDeviceNumber(String deviceNumber) {
		this.deviceNumber = deviceNumber;
	}
	public String getProductionKey() {
		return productionKey;
	}
	public void setProductionKey(String productionKey) {
		this.productionKey = productionKey;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
}
