package com.kenscorp.model.request;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "INV_ITEM_DTLS")
public class ItemDetail implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 6L;
	
	@Id
	@Column(name="INV_ITEM_ID")
	@GeneratedValue(strategy=GenerationType.AUTO,generator="native")
	@GenericGenerator(name = "native",strategy = "native")
	private Long id;
	@ManyToOne(optional=false)
    @JoinColumn(name="INV_ID",referencedColumnName="INV_ID")
	private Invoice invoice;	
	private String hsCode;
	private String hsDesc;
	@Column(name="CAT")
	private String category;
	@Column(name="QTY")
	private Float quantity;
	@Column(name="UNIT_PRICE")
	private Float unitPrice;
	@Column(name="ITEM_AMT")
	private Float itemAmount;
	@Column(name="TAX_RATE")
	private Float taxRate;
	@Column(name="TAX_AMT")
	private Float taxAmount;
	
	public ItemDetail() {
		super();
	}
	
	public ItemDetail(String hsCode, String hsDesc, String category,
			Float quantity, Float unitPrice, Float itemAmount, Float taxRate,
			Float taxAmount) {
		super();
		this.hsCode = hsCode;
		this.hsDesc = hsDesc;
		this.category = category;
		this.quantity = quantity;
		this.unitPrice = unitPrice;
		this.itemAmount = itemAmount;
		this.taxRate = taxRate;
		this.taxAmount = taxAmount;
	}
	
	public ItemDetail(Long id, String hsCode, String hsDesc, String category,
			Float quantity, Float unitPrice, Float itemAmount, Float taxRate,
			Float taxAmount) {
		this(hsCode, hsDesc, category, quantity, unitPrice, itemAmount, taxRate, taxAmount);
		this.id = id;		
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Invoice getInvoice() {
		return invoice;
	}

	public void setInvoice(Invoice invoice) {
		this.invoice = invoice;
	}

	@JsonProperty("HSCode")
	public String getHsCode() {
		return hsCode;
	}

	public void setHsCode(String hsCode) {
		this.hsCode = hsCode;
	}

	@JsonProperty("HSDesc")
	public String getHsDesc() {
		return hsDesc;
	}

	public void setHsDesc(String hsDesc) {
		this.hsDesc = hsDesc;
	}

	@JsonProperty("Category")
	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	@JsonProperty("Quantity")
	public Float getQuantity() {
		return quantity;
	}

	public void setQuantity(Float quantity) {
		this.quantity = quantity;
	}

	@JsonProperty("UnitPrice")
	public Float getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(Float unitPrice) {
		this.unitPrice = unitPrice;
	}

	@JsonProperty("ItemAmount")
	public Float getItemAmount() {
		return itemAmount;
	}

	public void setItemAmount(Float itemAmount) {
		this.itemAmount = itemAmount;
	}

	@JsonProperty("TaxRate")
	public Float getTaxRate() {
		return taxRate;
	}

	public void setTaxRate(Float taxRate) {
		this.taxRate = taxRate;
	}

	@JsonProperty("TaxAmount")
	public Float getTaxAmount() {
		return taxAmount;
	}

	public void setTaxAmount(Float taxAmount) {
		this.taxAmount = taxAmount;
	}
	
}