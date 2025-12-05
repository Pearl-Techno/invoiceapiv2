package com.kenscorp.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "EOD_LOG")
public class EODSummaryHeader implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 4L;
	
	@Id
	@Column(name="EOD_ID")
	@GeneratedValue(strategy=GenerationType.AUTO,generator="native")
	@GenericGenerator(name = "native",strategy = "native")
	private Long id;
	//@Column(name="DATE")
	private String dateOfTransmission; //": "2017-12-01T18:08:10",
	@Column(name="DATE")
	private String dateOfEODSummary;
	//@Column(name="")
	private String pinOfSupplier; //PINOfSupplier
    @Column(name="TOT_INV_CNT")
    private Long numberOfInvoicesSentOfTheDay;
	@Column(name="TOT_INV_AMT")
	private Float totalInoviceAmountOfTheDay;
	@Column(name="TOT_TAX_AMT")
	private Float totalTaxAmountOfTheDay;
	@Column(name="TOT_TAXBL_AMT")
	private Float totalTaxableAmountOfTheDay;
	
    public EODSummaryHeader() {
		super();
	}
	
    public EODSummaryHeader(String dateOfTransmission, String dateOfEODSummary, 
    		String pinOfSupplier, Long numberOfInvoicesSentOfTheDay,
    		Float totalInoviceAmountOfTheDay, Float totalTaxAmountOfTheDay,
    		Float totalTaxableAmountOfTheDay) {
		super();
		this.dateOfTransmission = dateOfTransmission;
		this.dateOfEODSummary = dateOfEODSummary;
		this.pinOfSupplier = pinOfSupplier;
		this.numberOfInvoicesSentOfTheDay = numberOfInvoicesSentOfTheDay;
		this.totalInoviceAmountOfTheDay = totalInoviceAmountOfTheDay;
		this.totalTaxAmountOfTheDay = totalTaxAmountOfTheDay;
		this.totalTaxableAmountOfTheDay = totalTaxableAmountOfTheDay;
	}
    
    public EODSummaryHeader(Long id, String dateOfTransmission, String dateOfEODSummary, 
    		String pinOfSupplier, Long numberOfInvoicesSentOfTheDay,
    		Float totalInvoiceAmountOfTheDay, Float totalTaxAmountOfTheDay,
    		Float totalTaxableAmountOfTheDay) {
		this(dateOfTransmission,dateOfEODSummary, pinOfSupplier, 
				numberOfInvoicesSentOfTheDay,totalInvoiceAmountOfTheDay, 
				totalTaxAmountOfTheDay, totalTaxableAmountOfTheDay);
		this.id = id;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	@JsonProperty("DateOfTransmission")
	public String getDateOfTransmission() {
		return dateOfTransmission;
	}

	public void setDateOfTransmission(String dateOfTransmission) {
		this.dateOfTransmission = dateOfTransmission;
	}

	@JsonProperty("DateOfEODSummary")
	public String getDateOfEODSummary() {
		return dateOfEODSummary;
	}

	public void setDateOfEODSummary(String dateOfEODSummary) {
		this.dateOfEODSummary = dateOfEODSummary;
	}

	@JsonProperty("PINOfSupplier")
	public String getPinOfSupplier() {
		return pinOfSupplier;
	}

	public void setPinOfSupplier(String pinOfSupplier) {
		this.pinOfSupplier = pinOfSupplier;
	}

	@JsonProperty("NumberOfInvoicesSentOfTheDay")
	public Long getNumberOfInvoicesSentOfTheDay() {
		return numberOfInvoicesSentOfTheDay;
	}

	public void setNumberOfInvoicesSentOfTheDay(Long numberOfInvoicesSentOfTheDay) {
		this.numberOfInvoicesSentOfTheDay = numberOfInvoicesSentOfTheDay;
	}
	
	@JsonProperty("TotalInoviceAmountOfTheDay")
	public Float getTotalInoviceAmountOfTheDay() {
		return totalInoviceAmountOfTheDay;
	}

	public void setTotalInoviceAmountOfTheDay(Float totalInoviceAmountOfTheDay) {
		this.totalInoviceAmountOfTheDay = totalInoviceAmountOfTheDay;
	}

	@JsonProperty("TotalTaxAmountOfTheDay")
	public Float getTotalTaxAmountOfTheDay() {
		return totalTaxAmountOfTheDay;
	}

	public void setTotalTaxAmountOfTheDay(Float totalTaxAmountOfTheDay) {
		this.totalTaxAmountOfTheDay = totalTaxAmountOfTheDay;
	}

	@JsonProperty("TotalTaxableAmountOfTheDay")
	public Float getTotalTaxableAmountOfTheDay() {
		return totalTaxableAmountOfTheDay;
	}

	public void setTotalTaxableAmountOfTheDay(Float totalTaxableAmountOfTheDay) {
		this.totalTaxableAmountOfTheDay = totalTaxableAmountOfTheDay;
	}

}