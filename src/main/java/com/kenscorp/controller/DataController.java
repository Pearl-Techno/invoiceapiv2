package com.kenscorp.controller;

import java.util.ArrayList;
import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kenscorp.model.Data;
import com.kenscorp.model.Middleware;
import com.kenscorp.model.response.HandshakingDetail;
import com.kenscorp.model.response.Response;
import com.kenscorp.model.response.ResponseData;
import com.kenscorp.service.DataService;
import com.kenscorp.service.EODSummaryService;
import com.kenscorp.service.InvoiceService;
import com.kenscorp.service.MiddlewareService;
import com.kenscorp.service.TaxPayerService;

/**
 * REST controller for handling invoice data, handshake operations, and EOD
 * summaries.
 */
@RestController
public class DataController {

	// Services injected via constructor injection (Spring-managed)
	@Autowired
	private DataService dataService;
	@Autowired
	private InvoiceService invoiceService;
	@Autowired
	private TaxPayerService taxPayerService;
	@Autowired
	private MiddlewareService middlewareService;
	@Autowired
	private EODSummaryService eodSummaryService;

	/**
	 * GET /list - Retrieve all stored data entries (for testing or debugging).
	 */
	@GetMapping("/list")
	public List<Data> getAll() {
		System.out.println("Data Controller getAll()");
		return dataService.findAll();
	}

	/**
	 * POST /save/receiveInvoicetDtls - Receive invoice details from devices.
	 *
	 * If the device hasn't completed handshake, returns handshake response.
	 * Otherwise, processes and saves each invoice.
	 */
	@PostMapping("/save/receiveInvoicetDtls")
	public ResponseEntity<ResponseData> createData(
			@Valid @RequestBody(required = false) String dataStr,
			@RequestParam(value = "MSN", required = false) String deviceSerialNo,
			@RequestParam(value = "MTYP", required = false) String deviceType) {

		ResponseData responseData = new ResponseData();
		Response response = new Response();
		boolean isHandshaking = false;

		try {
			ObjectMapper mapper = new ObjectMapper();
			mapper.configure(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY, true);

			List<Data> datas = new ArrayList<>();

			Data data = new Data();
			data.setRequestStr(dataStr);
			dataService.save(data);

			// Parse JSON string into Java object
			if (dataStr != null && !dataStr.isEmpty()) {
				datas = mapper.readValue(dataStr, new TypeReference<List<Data>>() {
				});
			} else {
				System.out.println("No data received in request");
			}

			Middleware middleware = middlewareService.findByMiddlewareSerialNumber(deviceSerialNo);

			if (middleware == null || !Boolean.TRUE.equals(middleware.getHandshakeDone())) {
				isHandshaking = true;
			}

			if (isHandshaking) {
				response = handShake(deviceSerialNo);
			} else {
				response = processData(datas);
			}

		} catch (Exception e) {
			e.printStackTrace();
			response.getResult().setMessage(e.getMessage());
			response.getResult().setStatus(Response.NOK);
		}

		responseData.setResponse(response);
		return ResponseEntity.ok(responseData);
	}

	/**
	 * GET /data/{id} - Retrieve a specific Data entry by ID.
	 */
	@GetMapping("/data/{id}")
	public ResponseEntity<Data> getDataById(@PathVariable(value = "id") Long dataId) {
		return dataService.findById(dataId)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	/**
	 * PUT /data/{id} - Update an existing Data entry.
	 */
	@PutMapping("/data/{id}")
	public ResponseEntity<Data> updateData(
			@PathVariable(value = "id") Long noteId,
			@Valid @RequestBody String dataStr) {

		return dataService.findById(noteId)
				.map(data -> {
					data.setRequestStr(dataStr);
					Data updatedData = dataService.save(data);
					return ResponseEntity.ok(updatedData);
				})
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	/**
	 * POST /save/receiveEODSummaryDtls - Save End of Day summary data.
	 */
	@PostMapping("/save/receiveEODSummaryDtls")
	public ResponseEntity<ResponseData> saveEODSummary(
			@Valid @RequestBody(required = false) String dataStr,
			@RequestParam(value = "MSN", required = false) String deviceSerialNo,
			@RequestParam(value = "MTYP", required = false) String deviceType) {

		ResponseData responseData = new ResponseData();
		Response response = new Response();

		try {
			ObjectMapper mapper = new ObjectMapper();
			Data data = mapper.readValue(dataStr, Data.class);

			Middleware mdw = middlewareService.findByMiddlewareSerialNumber(deviceSerialNo);

			if (mdw != null && mdw.getTaxPayer() != null &&
					mdw.getTaxPayer().getTin().equals(data.getRequest().getEodSummaryHeader().getPinOfSupplier())) {

				dataService.save(data);
				eodSummaryService.save(data.getRequest().getEodSummaryHeader());

				response.getResult().setResponseCode(Response.OKSuccessfullyReceivedInvoiceData);
				response.getResult().setMessage("Successfully Received EOD Header");
				response.getResult().setStatus(Response.OK);
			} else {
				response.getResult().setResponseCode(Response.NOKMiddlewareSerialNumberIsInvalid);
				response.getResult().setMessage("Supplier PIN Invalid");
				response.getResult().setStatus(Response.NOK);
			}

		} catch (Exception e) {
			e.printStackTrace();
			response.getResult().setMessage(e.getMessage());
			response.getResult().setStatus(Response.NOK);
		}

		responseData.setResponse(response);
		return ResponseEntity.ok(responseData);
	}

	/**
	 * Helper method to perform handshake with device.
	 */
	private Response handShake(String deviceSerialNo) {
		Response response = new Response();
		try {
			HandshakingDetail handshakingDetail = new HandshakingDetail();
			Middleware mdw = middlewareService.findByMiddlewareSerialNumber(deviceSerialNo);

			if (mdw != null && mdw.getTaxPayer() != null) {
				handshakingDetail.setNameOfSupplier(mdw.getTaxPayer().getName());
				handshakingDetail.setPinOfSupplier(mdw.getTaxPayer().getTin());
				response.getResult().setResponseCode(Response.OK_SuccessfullyPaired);
				response.getResult().setMessage("Successfully Paired");

				if (mdw.getHandshakeDone() == null || !mdw.getHandshakeDone()) {
					mdw.setHandshakeDone(true);
					middlewareService.save(mdw);
				}
			} else {
				response.getResult().setResponseCode(Response.NOKMiddlewareSerialNumberIsInvalid);
				response.getResult().setMessage("Invalid Middleware Serial Number");
			}

			handshakingDetail.setDeviceNumber(deviceSerialNo);
			response.getResult().setHandshakingDetail(handshakingDetail);
			response.getResult().setStatus(Response.OK);

		} catch (Exception e) {
			response.getResult().setMessage(e.getMessage());
			response.getResult().setStatus(Response.NOK);
		}
		return response;
	}

	/**
	 * Process incoming invoice data and save to database.
	 */
	private Response processData(List<Data> datas) {
		Response response = new Response();

		try {
			for (Data dt : datas) {
				if (dt.getRequest() != null && dt.getRequest().getBatchDetail() != null) {
					String msn = dt.getRequest().getBatchHeader().getMiddlewareSerialNumber();
					Middleware middleware = middlewareService.findByMiddlewareSerialNumber(msn);

					if (middleware != null && dt.getRequest().getBatchDetail().getInvoices() != null) {
						for (com.kenscorp.model.request.Invoice inv : dt.getRequest().getBatchDetail().getInvoices()) {
							inv.setMiddleware(middleware);
							invoiceService.save(inv);
						}
					}
				}
			}

			response.getResult().setResponseCode(Response.OKSuccessfullyReceivedInvoiceData);
			response.getResult().setMessage("Successfully Received Invoice Data");
			response.getResult().setStatus(Response.OK);

		} catch (Exception e) {
			e.printStackTrace();
			response.getResult().setMessage(e.getMessage());
			response.getResult().setStatus(Response.NOK);
		}
		return response;
	}

	/**
	 * POST /resetHandshaking - Reset handshake status for a device.
	 */
	@PostMapping("/resetHandshaking")
	public ResponseEntity<Middleware> resetHandshaking(
			@RequestParam(value = "MSN", required = true) String deviceSerialNo,
			@RequestParam(value = "status", required = false) Boolean handshakeDone) {

		Middleware mdw = middlewareService.findByMiddlewareSerialNumber(deviceSerialNo);

		if (mdw != null) {
			mdw.setHandshakeDone(handshakeDone != null ? handshakeDone : false);
			middlewareService.save(mdw);
		}

		return ResponseEntity.ok(mdw);
	}
}