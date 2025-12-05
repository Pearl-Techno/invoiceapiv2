package com.kenscorp.model.response;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class InvalidDataException implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 9L;
	
	private List<Exception> exceptions;

	
	public InvalidDataException() {
		super();
		exceptions = new ArrayList<Exception>();
	}

	public List<Exception> getExceptions() {
		return exceptions;
	}

	public void setExceptions(List<Exception> exceptions) {
		this.exceptions = exceptions;
	}
	
}
