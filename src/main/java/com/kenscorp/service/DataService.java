package com.kenscorp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.kenscorp.model.Data;

/**
 * Repository interface for managing Data entities.
 * Provides basic CRUD operations and pagination support.
 */
@Repository
public interface DataService extends PagingAndSortingRepository<Data, Long> {

	// These methods are already inherited from PagingAndSortingRepository
	// Uncomment only if you plan to add custom query methods here

	/*
	 * Retrieve all data entries as a list.
	 */
	List<Data> findAll();

	/*
	 * Retrieve paginated data.
	 */
	Page<Data> findAll(Pageable pageable);

	/*
	 * Count total number of Data entries.
	 */
	long count();
}