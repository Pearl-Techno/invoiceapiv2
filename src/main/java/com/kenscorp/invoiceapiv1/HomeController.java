package com.kenscorp.invoiceapiv1;

import java.util.HashMap;
import java.util.Map;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.view.RedirectView;

@RestController
public class HomeController {

    @RequestMapping(value = "/", method = { RequestMethod.GET, RequestMethod.POST, RequestMethod.OPTIONS })
    public Object home() {
        // Check if user is authenticated
        if (SecurityContextHolder.getContext().getAuthentication() != null &&
                SecurityContextHolder.getContext().getAuthentication().isAuthenticated() &&
                !SecurityContextHolder.getContext().getAuthentication().getPrincipal().equals("anonymousUser")) {
            // Redirect authenticated users to dashboard
            return new RedirectView("/dashboard");
        }
        // Return JSON for API clients (e.g., POST or OPTIONS)
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "Invoice API v1 is running");
        response.put("path", "/");
        return response;
    }
}