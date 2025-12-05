package com.kenscorp.service;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.kenscorp.model.ProvisionalVAT;
import com.kenscorp.model.request.Invoice;

/**
 * Repository interface for Invoice-related database operations.
 * Contains custom JPQL queries for VAT reporting and invoice lookup.
 */
@Repository
public interface InvoiceService extends PagingAndSortingRepository<Invoice, Long> {

	/**
	 * Get sales VAT summary by TIN, month, and year.
	 *
	 * Uses named parameters (:tin, :mnt, :yr) to avoid illegal JDBC-style
	 * parameters (?).
	 */
	@Modifying(clearAutomatically = true)
	@Query("SELECT " +
			"    new com.kenscorp.model.ProvisionalVAT(DATE_FORMAT(i.invoiceDate,'%Y-%m'), " +
			"    sum(i.totalInvoiceAmount), sum(i.totalTaxAmount), 0.0, 0.0) " +
			"FROM Invoice i " +
			"WHERE i.invoiceType = 'Original' " +
			"  AND i.middleware.taxPayer.tin = :tin " +
			"  AND month(i.invoiceDate) = :mnt " +
			"  AND year(i.invoiceDate) = :yr " +
			"GROUP BY DATE_FORMAT(i.invoiceDate,'%Y-%m'), i.middleware.taxPayer")
	List<ProvisionalVAT> findProvisionalVATMonthYearByTinAndMonthAndYear(
			@Param("tin") String tin,
			@Param("mnt") int mnt,
			@Param("yr") int yr);

	/**
	 * Get purchase VAT summary by TIN, month, and year.
	 *
	 * Uses named parameters (:tin, :mnt, :yr) to avoid illegal JDBC-style
	 * parameters (?).
	 */
	@Modifying(clearAutomatically = true)
	@Query("SELECT " +
			"    new com.kenscorp.model.ProvisionalVAT(DATE_FORMAT(i.invoiceDate,'%Y-%m'), " +
			"    0.0, 0.0, sum(i.totalInvoiceAmount), sum(i.totalTaxAmount)) " +
			"FROM Invoice i " +
			"WHERE i.invoiceType = 'Original' " +
			"  AND i.pinOfBuyer = :tin " +
			"  AND month(i.invoiceDate) = :mnt " +
			"  AND year(i.invoiceDate) = :yr " +
			"GROUP BY DATE_FORMAT(i.invoiceDate,'%Y-%m'), i.pinOfBuyer")
	List<ProvisionalVAT> findProvisionalVATPurchaseMonthYearByTinAndMonthAndYear(
			@Param("tin") String tin,
			@Param("mnt") int mnt,
			@Param("yr") int yr);

	////////////////////////////////////////////////////////////////////////////////////
	// COMMENTED OUT: Legacy methods using positional parameters
	// These should NOT be uncommented without replacing ? with :paramName
	////////////////////////////////////////////////////////////////////////////////////

	/*
	 * @Modifying(clearAutomatically = true)
	 * 
	 * @Query("SELECT ... WHERE i.middleware.taxPayer.tin = ? ...")
	 * List<ProvisionalVAT> findProvisionalVATMonthYearByTinAndMonthAndYear(String
	 * tin, int mnt, int yr);
	 * 
	 * @Modifying(clearAutomatically = true)
	 * 
	 * @Query("SELECT ... WHERE i.pinOfBuyer = ? ...")
	 * List<ProvisionalVAT>
	 * findProvisionalVATPurchaseMonthYearByTinAndMonthAndYear(String tin, int mnt,
	 * int yr);
	 */

	////////////////////////////////////////////////////////////////////////////////////

	/**
	 * Fetch all invoices for a given TIN, month, and year.
	 */
	@Query("SELECT i FROM Invoice i " +
			"WHERE i.invoiceType = 'Original' " +
			"  AND i.middleware.taxPayer.tin = :tin " +
			"  AND month(i.invoiceDate) = :mnt " +
			"  AND year(i.invoiceDate) = :yr")
	List<Invoice> findAllInvoiceByTinAndMonthAndYear(
			@Param("tin") String tin,
			@Param("mnt") int mnt,
			@Param("yr") int yr);

	/**
	 * Fetch all purchase invoices for a given TIN, month, and year.
	 */
	@Query("SELECT i FROM Invoice i " +
			"WHERE i.invoiceType = 'Original' " +
			"  AND i.pinOfBuyer = :tin " +
			"  AND month(i.invoiceDate) = :mnt " +
			"  AND year(i.invoiceDate) = :yr")
	List<Invoice> findAllPurchaseInvoiceByTinAndMonthAndYear(
			@Param("tin") String tin,
			@Param("mnt") int mnt,
			@Param("yr") int yr);

}