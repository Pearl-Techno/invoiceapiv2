package com.kenscorp.model.request;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.kenscorp.model.Middleware;

@Entity
@Table(name = "INV_DTLS")
public class Invoice implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 5L;
	
	@Id
	@Column(name="INV_ID")
	@GeneratedValue(strategy=GenerationType.AUTO,generator="native")
	@GenericGenerator(name = "native",strategy = "native")
	private Long id;
	
	@Column(name="TR_SYS_INV_NUM")
	private String traderSystemInvoiceNumber;
	@Column(name="MW_INV_NUM")
	private String middlewareInvoiceNumber;
    @Column(name="INV_NUM")
    private String relevantInvoiceNumber;
    @ManyToOne(optional=false)
    @JoinColumn(name="MW_ID",referencedColumnName="MW_ID")
    private Middleware middleware;
    @Column(name="")
    private String qrCode;
    @Column(name="DISC")
    private Float discount;
    @Column(name="INV_TYP")
    private String invoiceType;
    @Column(name="INV_CAT")
    private String invoiceCategory;
    @Column(name="INV_DT")
    private String invoiceDate; //": "2017-12-01T18:08:09",
    
    @Column(name="BUYER_TP_ID")
    private String pinOfBuyer;
    //@ManyToOne(optional=false)
    //@JoinColumn(name="BUYER_TP_ID",referencedColumnName="TP_ID")
    //private TaxPayer taxPayer;
    @Column(name="EXMPTN_NUM")
    private String exemptionNumber;
    @Column(name="TOT_INV_AMT")
    private Float totalInvoiceAmount;
    @Column(name="TOT_TAX_AMT")
    private Float totalTaxAmount;
    @Column(name="TOT_TAXBL_AMT")
    private Float totalTaxableAmount;
    
    @OneToMany(cascade = CascadeType.ALL,mappedBy="invoice")
    private List<ItemDetail> itemDetails = new ArrayList<ItemDetail>();
	
    public Invoice() {
		super();
	}
    

    
	public Invoice(String traderSystemInvoiceNumber,
			String middlewareInvoiceNumber, String relevantInvoiceNumber,
			String qrCode, Float discount, String invoiceType,
			String invoiceCategory, String invoiceDate, String pinOfBuyer,
			String exemptionNumber, Float totalInvoiceAmount,
			Float totalTaxAmount, Float totalTaxableAmount,
			ArrayList<ItemDetail> itemDetails) {
		super();
		this.traderSystemInvoiceNumber = traderSystemInvoiceNumber;
		this.middlewareInvoiceNumber = middlewareInvoiceNumber;
		this.relevantInvoiceNumber = relevantInvoiceNumber;
		this.qrCode = qrCode;
		this.discount = discount;
		this.invoiceType = invoiceType;
		this.invoiceCategory = invoiceCategory;
		this.invoiceDate = invoiceDate;
		this.pinOfBuyer = pinOfBuyer;
		this.exemptionNumber = exemptionNumber;
		this.totalInvoiceAmount = totalInvoiceAmount;
		this.totalTaxAmount = totalTaxAmount;
		this.totalTaxableAmount = totalTaxableAmount;
		this.itemDetails = itemDetails;
	}


	public Invoice(Long id, String traderSystemInvoiceNumber,
			String middlewareInvoiceNumber, String relevantInvoiceNumber,
			String qrCode, Float discount, String invoiceType,
			String invoiceCategory, String invoiceDate, String pinOfBuyer,
			String exemptionNumber, Float totalInvoiceAmount,
			Float totalTaxAmount, Float totalTaxableAmount,
			ArrayList<ItemDetail> itemDetails) {
		this(traderSystemInvoiceNumber,
				middlewareInvoiceNumber, relevantInvoiceNumber,
				qrCode, discount, invoiceType,
				invoiceCategory, invoiceDate, pinOfBuyer,
				exemptionNumber, totalInvoiceAmount,
				totalTaxAmount, totalTaxableAmount,
				itemDetails);
		this.id = id;		
	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	@JsonProperty("TraderSystemInvoiceNumber")
	public String getTraderSystemInvoiceNumber() {
		return traderSystemInvoiceNumber;
	}

	public void setTraderSystemInvoiceNumber(String traderSystemInvoiceNumber) {
		this.traderSystemInvoiceNumber = traderSystemInvoiceNumber;
	}
	
	@JsonProperty("MiddlewareInvoiceNumber")
	public String getMiddlewareInvoiceNumber() {
		return middlewareInvoiceNumber;
	}

	public void setMiddlewareInvoiceNumber(String middlewareInvoiceNumber) {
		this.middlewareInvoiceNumber = middlewareInvoiceNumber;
	}

	@JsonProperty("RelevantInvoiceNumber")
	public String getRelevantInvoiceNumber() {
		return relevantInvoiceNumber;
	}

	public void setRelevantInvoiceNumber(String relevantInvoiceNumber) {
		this.relevantInvoiceNumber = relevantInvoiceNumber;
	}
	
	public Middleware getMiddleware() {
		return middleware;
	}

	public void setMiddleware(Middleware middleware) {
		this.middleware = middleware;
	}

	@JsonProperty("QRCode")
	public String getQrCode() {
		return qrCode;
	}

	public void setQrCode(String qrCode) {
		this.qrCode = qrCode;
	}

	@JsonProperty("Discount")
	public Float getDiscount() {
		return discount;
	}

	public void setDiscount(Float discount) {
		this.discount = discount;
	}

	@JsonProperty("InvoiceType")
	public String getInvoiceType() {
		return invoiceType;
	}

	public void setInvoiceType(String invoiceType) {
		this.invoiceType = invoiceType;
	}

	@JsonProperty("InvoiceCategory")
	public String getInvoiceCategory() {
		return invoiceCategory;
	}

	public void setInvoiceCategory(String invoiceCategory) {
		this.invoiceCategory = invoiceCategory;
	}

	@JsonProperty("InvoiceDate")
	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	@JsonProperty("PINOfBuyer")
	public String getPinOfBuyer() {
		return pinOfBuyer;
	}

	public void setPinOfBuyer(String pinOfBuyer) {
		this.pinOfBuyer = pinOfBuyer;
	}

	/*@ManyToOne(optional=false)
    @JoinColumn(name="BUYER_TP_ID",referencedColumnName="TP_ID")
	public TaxPayer getTaxPayer() {
		return taxPayer;
	}

	public void setTaxPayer(TaxPayer taxPayer) {
		this.taxPayer = taxPayer;
	}*/

	@JsonProperty("ExemptionNumber")
	public String getExemptionNumber() {
		return exemptionNumber;
	}

	public void setExemptionNumber(String exemptionNumber) {
		this.exemptionNumber = exemptionNumber;
	}

	@JsonProperty("TotalInvoiceAmount")
	public Float getTotalInvoiceAmount() {
		return totalInvoiceAmount;
	}

	public void setTotalInvoiceAmount(Float totalInvoiceAmount) {
		this.totalInvoiceAmount = totalInvoiceAmount;
	}

	@JsonProperty("TotalTaxAmount")
	public Float getTotalTaxAmount() {
		return totalTaxAmount;
	}

	public void setTotalTaxAmount(Float totalTaxAmount) {
		this.totalTaxAmount = totalTaxAmount;
	}

	@JsonProperty("TotalTaxableAmount")
	public Float getTotalTaxableAmount() {
		return totalTaxableAmount;
	}

	public void setTotalTaxableAmount(Float totalTaxableAmount) {
		this.totalTaxableAmount = totalTaxableAmount;
	}

	@JsonProperty("ItemDetails")
	public List<ItemDetail> getItemDetails() {
		return itemDetails;
	}

	public void setItemDetails(List<ItemDetail> itemDetails) {
		this.itemDetails = itemDetails;
		for(ItemDetail itmDtl : this.itemDetails){
			itmDtl.setInvoice(this);
		}
	}	
	
}