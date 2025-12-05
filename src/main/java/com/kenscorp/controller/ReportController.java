package com.kenscorp.controller;

import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.annotation.Secured;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.kenscorp.model.Data;
import com.kenscorp.model.ProvisionalVAT;
import com.kenscorp.model.ReportCriteriaForm;
import com.kenscorp.model.TaxPayer;
import com.kenscorp.model.request.Invoice;
import com.kenscorp.service.DataService;
import com.kenscorp.service.InvoiceService;
import com.kenscorp.service.TaxPayerService;

/**
 * Controller for handling report generation in the application.
 * Includes VAT return reports, invoice listings, and purchase reports.
 */
@Controller
@Secured({ "ADMIN", "USER" })
public class ReportController {

	@Autowired
	DataService dataService;

	@Autowired
	InvoiceService invoiceService;

	@Autowired
	TaxPayerService taxPayerService;

	/**
	 * GET /listjson - Show JSON list of all data entries.
	 */
	@GetMapping("/listjson")
	public ModelAndView showDataList() {
		Iterable<Data> dataList = dataService.findAll();
		ModelAndView model = new ModelAndView("listjson");
		model.addObject("dataList", dataList);
		return model;
	}

	/**
	 * GET /invoiceReport - Paginated view of invoices.
	 */
	@Transactional(readOnly = true)
	@GetMapping("/invoiceReport")
	public ModelAndView showInvoiceReport(Pageable pageable) {
		int pageCount = (int) Math.ceil((double) dataService.count() / pageable.getPageSize());
		Iterable<Data> dataList = dataService.findAll(pageable);

		ModelAndView model = new ModelAndView("invoiceReport");
		model.addObject("dataList", dataList);
		model.addObject("pageCount", pageCount);
		return model;
	}

	/**
	 * GET /provisionalVATReturnReportCriteria - Display form for VAT return report
	 * criteria.
	 */
	@Transactional(readOnly = true)
	@GetMapping("/provisionalVATReturnReportCriteria")
	public String showVatReturnCriteriaForm(Model model) {
		ReportCriteriaForm reportCriteriaForm = new ReportCriteriaForm();
		reportCriteriaForm.setYear(Calendar.getInstance().get(Calendar.YEAR));

		List<TaxPayer> taxpayerList = taxPayerService.findAll();
		Map<String, String> tinList = new HashMap<>();
		Hashtable<String, String> monthList = new Hashtable<>();

		for (TaxPayer taxPayer : taxpayerList) {
			tinList.put(taxPayer.getTin(), taxPayer.getTin());
		}

		// Populate months
		monthList.put("1", "Jan");
		monthList.put("2", "Feb");
		monthList.put("3", "Mar");
		monthList.put("4", "Apr");
		monthList.put("5", "May");
		monthList.put("6", "Jun");
		monthList.put("7", "Jul");
		monthList.put("8", "Aug");
		monthList.put("9", "Sep");
		monthList.put("10", "Oct");
		monthList.put("11", "Nov");
		monthList.put("12", "Dec");

		reportCriteriaForm.setTinList(tinList);
		reportCriteriaForm.setMonthList(monthList);

		model.addAttribute("taxpayerList", taxpayerList);
		model.addAttribute("reportCriteriaForm", reportCriteriaForm);
		model.addAttribute("monthList", monthList);
		model.addAttribute("tinList", tinList);

		return "provisionalVATReturnReportCriteria";
	}

	/**
	 * POST /provisionalVATReturnReport - Generate VAT return report based on
	 * selected criteria.
	 */
	@Transactional(readOnly = true)
	@PostMapping("/provisionalVATReturnReport")
	public String generateVatReturnReport(@ModelAttribute("reportCriteriaForm") ReportCriteriaForm form,
			Pageable pageable, Model model) {

		Iterable<ProvisionalVAT> salesList = invoiceService.findProvisionalVATMonthYearByTinAndMonthAndYear(
				form.getTin(), form.getMonth(), form.getYear());

		Iterable<ProvisionalVAT> purchaseList = invoiceService.findProvisionalVATPurchaseMonthYearByTinAndMonthAndYear(
				form.getTin(), form.getMonth(), form.getYear());

		mergePurchaseData(salesList, purchaseList);

		int pageCount = countPages(salesList, pageable.getPageSize());

		model.addAttribute("provisionalVATList", salesList);
		model.addAttribute("pageCount", pageCount);
		model.addAttribute("tin", form.getTin());
		model.addAttribute("mnt", form.getMonth());
		model.addAttribute("yr", form.getYear());

		return "provisionalVATReturnReport";
	}

	private void mergePurchaseData(Iterable<ProvisionalVAT> salesList, Iterable<ProvisionalVAT> purchaseList) {
		if (!(purchaseList instanceof Collection))
			return;

		Object[] purchases = ((Collection<?>) purchaseList).toArray();
		if (purchases.length == 0)
			return;

		ProvisionalVAT purchase = (ProvisionalVAT) purchases[0];
		for (ProvisionalVAT sale : salesList) {
			sale.setTotalPurchaseAmt(purchase.getTotalPurchaseAmt());
			sale.setTotalInputTax(purchase.getTotalInputTax());
		}
	}

	private int countPages(Iterable<?> iterable, int pageSize) {
		if (!(iterable instanceof Collection))
			return 0;
		int size = ((Collection<?>) iterable).size();
		return (int) Math.ceil((double) size / pageSize);
	}

	/**
	 * GET /provisionalInvoiceReport - Show invoices by TIN, Month, Year.
	 */
	@Transactional(readOnly = true)
	@GetMapping("/provisionalInvoiceReport")
	public String showInvoicesByCriteria(@RequestParam String tin,
			@RequestParam Integer mnt,
			@RequestParam Integer yr,
			Pageable pageable, Model model) {

		Iterable<Invoice> invoiceList = invoiceService.findAllInvoiceByTinAndMonthAndYear(tin, mnt, yr);
		int pageCount = countPages(invoiceList, pageable.getPageSize());

		model.addAttribute("invoiceList", invoiceList);
		model.addAttribute("pageCount", pageCount);
		model.addAttribute("tin", tin);
		model.addAttribute("mnt", mnt);
		model.addAttribute("yr", yr);

		return "provisionalInvoiceReport";
	}

	/**
	 * GET /provisionalPurchaseReport - Show purchase invoices by TIN, Month, Year.
	 */
	@Transactional(readOnly = true)
	@GetMapping("/provisionalPurchaseReport")
	public String showPurchasesByCriteria(@RequestParam String tin,
			@RequestParam Integer mnt,
			@RequestParam Integer yr,
			Pageable pageable, Model model) {

		Iterable<Invoice> invoiceList = invoiceService.findAllPurchaseInvoiceByTinAndMonthAndYear(tin, mnt, yr);
		int pageCount = countPages(invoiceList, pageable.getPageSize());

		model.addAttribute("invoiceList", invoiceList);
		model.addAttribute("pageCount", pageCount);
		model.addAttribute("tin", tin);
		model.addAttribute("mnt", mnt);
		model.addAttribute("yr", yr);

		return "provisionalPurchaseInvoiceReport";
	}
}