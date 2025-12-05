package com.kenscorp.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name="MW_MST")
public class Middleware implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 3L;
	
	@Id
	@Column(name="MW_ID")
	@GeneratedValue(strategy=GenerationType.AUTO,generator="native")
	@GenericGenerator(name = "native",strategy = "native")
	private Long id;
	@Column(name="MWS_NO")
	private String middlewareSerialNumber;
	
	@OneToOne(optional=false)
    @JoinColumn(name="TP_ID", nullable=false, referencedColumnName="TP_ID")
	private TaxPayer taxPayer;
	
	private Boolean handshakeDone;
	
	public Middleware() {
		super();
	}

	
	public Middleware(String middlewareSerialNumber, TaxPayer taxPayer) {
		super();
		this.middlewareSerialNumber = middlewareSerialNumber;
		this.taxPayer = taxPayer;
	}

	public Middleware(String middlewareSerialNumber, TaxPayer taxPayer,Boolean handshakeDone) {
		super();
		this.middlewareSerialNumber = middlewareSerialNumber;
		this.taxPayer = taxPayer;
		this.handshakeDone = handshakeDone;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getMiddlewareSerialNumber() {
		return middlewareSerialNumber;
	}

	public void setMiddlewareSerialNumber(String middlewareSerialNumber) {
		this.middlewareSerialNumber = middlewareSerialNumber;
	}

	public TaxPayer getTaxPayer() {
		return taxPayer;
	}

	public void setTaxPayer(TaxPayer taxPayer) {
		this.taxPayer = taxPayer;
	}


	public Boolean getHandshakeDone() {
		return handshakeDone;
	}


	public void setHandshakeDone(Boolean handshakeDone) {
		this.handshakeDone = handshakeDone;
	}
	
}