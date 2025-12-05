package com.kenscorp.service;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kenscorp.model.TaxPayer;

/**
 * Repository interface for accessing and managing TaxPayer entities.
 */
@Repository
public interface TaxPayerService extends JpaRepository<TaxPayer, Long> {

	/**
	 * Find all taxpayers.
	 * This method is already provided by JpaRepository.
	 */
	List<TaxPayer> findAll();

	/**
	 * Find a taxpayer by their TIN (Tax Identification Number).
	 * Assumes the TaxPayer entity has a field named 'tin'.
	 */
	TaxPayer findByTin(String tin);
}