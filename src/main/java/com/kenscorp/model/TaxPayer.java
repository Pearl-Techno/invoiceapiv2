package com.kenscorp.model;

import java.io.Serializable;
import java.util.ArrayList;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name="TP_MST")
public class TaxPayer implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 3L;
	
	@Id
	@Column(name="TP_ID")
	@GeneratedValue(strategy=GenerationType.AUTO,generator="native")
	@GenericGenerator(name = "native",strategy = "native")
	private Long id;
	@Column(name="TIN")
	private String tin;
	@Column(name="TP_NAME")
	private String name;
	
	public TaxPayer() {
		super();
	}

	
	public TaxPayer(String tin) {
		super();
		this.tin = tin;
	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTin() {
		return tin;
	}

	public void setTin(String tin) {
		this.tin = tin;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}
	

}