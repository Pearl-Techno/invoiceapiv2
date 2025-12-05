package com.kenscorp.model.request;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.kenscorp.model.EODSummaryHeader;

public class Request implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 7L;
	
	long id;
	String hash;
	BatchHeader batchHeader;
	BatchDetail batchDetail;
	EODSummaryHeader eodSummaryHeader;
	
	public Request() {
		super();
	}
	
	public Request(String hash, BatchHeader batchHeader,
			BatchDetail batchDetail,EODSummaryHeader eodSummaryHeader) {
		super();
		this.hash = hash;
		this.batchHeader = batchHeader;
		this.batchDetail = batchDetail;
		this.eodSummaryHeader = eodSummaryHeader;
	}
	
	public Request(long id, String hash, BatchHeader batchHeader,
			BatchDetail batchDetail,EODSummaryHeader eodSummaryHeader) {
		this(hash, batchHeader,batchDetail,eodSummaryHeader);
		this.id = id;	
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	@JsonProperty("HASH")
	public String getHash() {
		return hash;
	}

	public void setHash(String hash) {
		this.hash = hash;
	}

	@JsonProperty("BATCHHEADER")
	public BatchHeader getBatchHeader() {
		return batchHeader;
	}

	public void setBatchHeader(BatchHeader batchHeader) {
		this.batchHeader = batchHeader;
	}

	@JsonProperty("BATCHDETAILS")
	public BatchDetail getBatchDetail() {
		return batchDetail;
	}

	public void setBatchDetail(BatchDetail batchDetail) {
		this.batchDetail = batchDetail;
	}

	@JsonProperty("EODSummaryHeader")
	public EODSummaryHeader getEodSummaryHeader() {
		return eodSummaryHeader;
	}

	public void setEodSummaryHeader(EODSummaryHeader eodSummaryHeader) {
		this.eodSummaryHeader = eodSummaryHeader;
	}		
	
	
}