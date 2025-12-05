package com.kenscorp.model;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;

@Entity
@Table(name="TRANS_OBJ_LOG")
public class TransactionObjLog implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 3L;
	@Id
	@Column(name="TRANS_ID")
	@GeneratedValue(strategy=GenerationType.AUTO,generator="native")
	@GenericGenerator(name = "native",strategy = "native")
	long id;
	@Column(name="TRANS_DT")
	Date date;
	@Column(name="TRANS_TYP")
	String type;//Start|Invlices|EOD end of day
	@Column(name="HASH")
	String hash;
	@Column(name="TRANS_STATUS")
	String status;
	
	public TransactionObjLog() {
		super();
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getHash() {
		return hash;
	}

	public void setHash(String hash) {
		this.hash = hash;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

}