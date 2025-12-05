package com.kenscorp.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kenscorp.model.EODSummaryHeader;

@Repository
public interface EODSummaryService extends JpaRepository<EODSummaryHeader, Long> {
	
}