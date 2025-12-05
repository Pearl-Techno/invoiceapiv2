package com.kenscorp.invoiceapiv1;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServletRequest;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomErrorController implements ErrorController {

    @RequestMapping("/error")
    public Map<String, Object> handleError(HttpServletRequest request) {
        Map<String, Object> response = new HashMap<>();
        Object status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
        response.put("status", status != null ? status : HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.put("error", HttpStatus.NOT_FOUND.getReasonPhrase());
        response.put("message", "The requested resource was not found");
        response.put("timestamp", System.currentTimeMillis());
        response.put("path", request.getAttribute(RequestDispatcher.ERROR_REQUEST_URI));
        return response;
    }
}