package com.kenscorp.invoiceapiv1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class DashboardController {

    @Autowired
    private InvoiceService invoiceService;
    
    @Autowired
    private MiddlewareService middlewareService;
    
    @Autowired
    private TaxPayerService taxPayerService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        // Sample data for dashboard - in real implementation, these would come from services
        model.addAttribute("totalInvoices", 1500);
        model.addAttribute("totalDevices", 10);
        model.addAttribute("totalTaxPayers", 30);
        model.addAttribute("totalRevenue", 250000.00);
        model.addAttribute("todayInvoices", 45);
        model.addAttribute("todayRevenue", 15000.00);
        model.addAttribute("avgInvoiceValue", 166.67);
        model.addAttribute("avgTaxRate", 15.0);
        
        // Sample data for charts
        model.addAttribute("revenueLabels", Arrays.asList("Jan", "Feb", "Mar", "Apr", "May", "Jun"));
        model.addAttribute("revenueData", Arrays.asList(12000, 19000, 15000, 18000, 21000, 17000));
        model.addAttribute("invoiceCountData", Arrays.asList(65, 59, 80, 81, 56, 55));
        model.addAttribute("deviceStatusData", Arrays.asList(7, 2, 1));
        model.addAttribute("taxPayerStatusData", Arrays.asList(25, 3, 2));
        
        // Sample recent invoices
        model.addAttribute("recentInvoices", Arrays.asList(
            createSampleInvoice("INV-001", "123456789", "DEV-001", 1500.00, 225.00, "PROCESSED"),
            createSampleInvoice("INV-002", "987654321", "DEV-002", 2300.00, 345.00, "PROCESSED"),
            createSampleInvoice("INV-003", "456789123", "DEV-003", 850.00, 127.50, "PENDING"),
            createSampleInvoice("INV-004", "321654987", "DEV-004", 4200.00, 630.00, "PROCESSED"),
            createSampleInvoice("INV-005", "789123456", "DEV-005", 1800.00, 270.00, "FAILED")
        ));
        
        // Sample top taxpayers
        model.addAttribute("topTaxPayers", Arrays.asList(
            createSampleTopTaxPayer("123456789", "ABC Company", 45000.00),
            createSampleTopTaxPayer("987654321", "XYZ Corp", 38000.00),
            createSampleTopTaxPayer("321654987", "GHI Inc", 32000.00),
            createSampleTopTaxPayer("789123456", "JKL Enterprises", 28000.00),
            createSampleTopTaxPayer("111222333", "MNO Services", 25000.00)
        ));
        
        model.addAttribute("pageTitle", "Dashboard");
        model.addAttribute("pageSubtitle", "Control panel");
        
        return "dashboard";
    }

    @GetMapping("/invoices")
    public String invoices(Model model) {
        // Sample data for invoices page
        model.addAttribute("invoices", Arrays.asList(
            createSampleInvoice("INV-001", "123456789", "DEV-001", 1500.00, 225.00, "PROCESSED"),
            createSampleInvoice("INV-002", "987654321", "DEV-002", 2300.00, 345.00, "PROCESSED"),
            createSampleInvoice("INV-003", "456789123", "DEV-003", 850.00, 127.50, "PENDING"),
            createSampleInvoice("INV-004", "321654987", "DEV-004", 4200.00, 630.00, "PROCESSED"),
            createSampleInvoice("INV-005", "789123456", "DEV-005", 1800.00, 270.00, "FAILED")
        ));
        
        // Sample data for charts
        model.addAttribute("invoiceTrendLabels", Arrays.asList("Jan", "Feb", "Mar", "Apr", "May", "Jun"));
        model.addAttribute("invoiceTrendData", Arrays.asList(65, 59, 80, 81, 56, 55));
        model.addAttribute("revenueTrendData", Arrays.asList(12000, 19000, 15000, 18000, 21000, 17000));
        model.addAttribute("invoiceStatusData", Arrays.asList(75, 20, 5));
        model.addAttribute("taxRateDistributionData", Arrays.asList(45, 30, 15, 10));
        
        // Sample top taxpayers by invoice value
        model.addAttribute("topTaxPayers", Arrays.asList(
            createSampleTopTaxPayerWithInvoiceCount("123456789", "ABC Company", 120, 45000.00),
            createSampleTopTaxPayerWithInvoiceCount("987654321", "XYZ Corp", 95, 38000.00),
            createSampleTopTaxPayerWithInvoiceCount("321654987", "GHI Inc", 88, 32000.00),
            createSampleTopTaxPayerWithInvoiceCount("789123456", "JKL Enterprises", 76, 28000.00),
            createSampleTopTaxPayerWithInvoiceCount("111222333", "MNO Services", 65, 25000.00)
        ));
        
        // Sample top selling items
        model.addAttribute("topSellingItems", Arrays.asList(
            createSampleItem("Laptop", 120, 12000.00, 1800.00),
            createSampleItem("Mouse", 250, 7500.00, 1125.00),
            createSampleItem("Keyboard", 180, 5400.00, 810.00),
            createSampleItem("Monitor", 85, 17000.00, 2550.00),
            createSampleItem("Headphones", 140, 4200.00, 630.00)
        ));
        
        model.addAttribute("pageTitle", "Invoices");
        model.addAttribute("pageSubtitle", "Manage invoices");
        
        return "invoices";
    }

    @GetMapping("/devices")
    public String devices(Model model) {
        // Sample data for devices page
        model.addAttribute("devices", Arrays.asList(
            createSampleDevice("DEV-001", "AA:BB:CC:DD:EE:FF", "123456789", "Device 1", "POS", true),
            createSampleDevice("DEV-002", "11:22:33:44:55:66", "987654321", "Device 2", "POS", true),
            createSampleDevice("DEV-003", "A1:B2:C3:D4:E5:F6", "456789123", "Device 3", "POS", false),
            createSampleDevice("DEV-004", "1A:2B:3C:4D:5E:6F", "321654987", "Device 4", "POS", true),
            createSampleDevice("DEV-005", "FF:EE:DD:CC:BB:AA", "789123456", "Device 5", "POS", true)
        ));
        
        // Sample data for charts
        model.addAttribute("deviceActivityLabels", Arrays.asList("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"));
        model.addAttribute("deviceActivityData", Arrays.asList(65, 59, 80, 81, 56, 55, 40));
        model.addAttribute("deviceStatusData", Arrays.asList(7, 2, 1));
        
        model.addAttribute("pageTitle", "Devices");
        model.addAttribute("pageSubtitle", "Manage devices");
        
        return "devices";
    }

    @GetMapping("/reports")
    public String reports(Model model) {
        // Sample data for reports page
        model.addAttribute("totalInvoices", 1500);
        model.addAttribute("totalRevenue", 250000.00);
        model.addAttribute("totalTax", 37500.00);
        model.addAttribute("avgInvoiceValue", 166.67);
        
        // Sample data for charts
        model.addAttribute("revenueLabels", Arrays.asList("Jan", "Feb", "Mar", "Apr", "May", "Jun"));
        model.addAttribute("revenueData", Arrays.asList(12000, 19000, 15000, 18000, 21000, 17000));
        model.addAttribute("taxData", Arrays.asList(1200, 1900, 1500, 1800, 2100, 1700));
        model.addAttribute("taxDistributionData", Arrays.asList(45, 30, 15, 10));
        model.addAttribute("invoiceStatusData", Arrays.asList(80, 15, 5));
        
        // Sample monthly reports
        model.addAttribute("monthlyReports", Arrays.asList(
            createSampleReport("Jan 2023", 120, 12000.00, 1200.00, 5.0),
            createSampleReport("Feb 2023", 135, 19000.00, 1900.00, 8.0),
            createSampleReport("Mar 2023", 110, 15000.00, 1500.00, -2.0),
            createSampleReport("Apr 2023", 125, 18000.00, 1800.00, 3.0),
            createSampleReport("May 2023", 140, 21000.00, 2100.00, 12.0),
            createSampleReport("Jun 2023", 130, 17000.00, 1700.00, -5.0)
        ));
        
        // Additional data for VAT reports
        model.addAttribute("vatSummaryData", Arrays.asList(15000, 8000, 7000));
        model.addAttribute("vatByRateData", Arrays.asList(12000, 8000, 3000));
        
        // Sample top taxpayers for reports
        model.addAttribute("topTaxPayers", Arrays.asList(
            createSampleTopTaxPayerWithTax("123456789", "ABC Company", 45000.00, 6750.00),
            createSampleTopTaxPayerWithTax("987654321", "XYZ Corp", 38000.00, 5700.00),
            createSampleTopTaxPayerWithTax("321654987", "GHI Inc", 32000.00, 4800.00),
            createSampleTopTaxPayerWithTax("789123456", "JKL Enterprises", 28000.00, 4200.00),
            createSampleTopTaxPayerWithTax("111222333", "MNO Services", 25000.00, 3750.00)
        ));
        
        model.addAttribute("pageTitle", "Reports");
        model.addAttribute("pageSubtitle", "Analytics and reports");
        
        return "reports";
    }

    @GetMapping("/taxpayers")
    public String taxpayers(Model model) {
        // Sample data for taxpayers page
        model.addAttribute("taxpayers", Arrays.asList(
            createSampleTaxPayer("123456789", "John Doe", "ABC Company", "123 Main St", true),
            createSampleTaxPayer("987654321", "Jane Smith", "XYZ Corp", "456 Oak Ave", true),
            createSampleTaxPayer("456789123", "Bob Johnson", "DEF Ltd", "789 Pine Rd", false),
            createSampleTaxPayer("321654987", "Alice Williams", "GHI Inc", "321 Elm St", true),
            createSampleTaxPayer("789123456", "Charlie Brown", "JKL Enterprises", "654 Maple Dr", true)
        ));
        
        // Sample data for charts
        model.addAttribute("taxPayerGrowthLabels", Arrays.asList("Jan", "Feb", "Mar", "Apr", "May", "Jun"));
        model.addAttribute("taxPayerGrowthData", Arrays.asList(12, 19, 3, 5, 2, 3));
        model.addAttribute("taxPayerStatusData", Arrays.asList(25, 3, 2));
        model.addAttribute("taxPayerCategoryData", Arrays.asList(15, 8, 5, 2));
        
        // Sample top taxpayers
        model.addAttribute("topTaxPayers", Arrays.asList(
            createSampleTopTaxPayer("123456789", "ABC Company", 45000.00),
            createSampleTopTaxPayer("987654321", "XYZ Corp", 38000.00),
            createSampleTopTaxPayer("321654987", "GHI Inc", 32000.00),
            createSampleTopTaxPayer("789123456", "JKL Enterprises", 28000.00),
            createSampleTopTaxPayer("111222333", "MNO Services", 25000.00)
        ));
        
        model.addAttribute("pageTitle", "Tax Payers");
        model.addAttribute("pageSubtitle", "Manage tax payers");
        
        return "taxpayers";
    }

    @GetMapping("/users")
    public String users(Model model) {
        // Sample data for users page
        model.addAttribute("users", Arrays.asList(
            createSampleUser("admin", "Admin User", "admin@example.com", "ADMIN", true, "2023-06-01 10:00:00"),
            createSampleUser("user1", "John Doe", "john@example.com", "USER", true, "2023-06-01 09:30:00"),
            createSampleUser("user2", "Jane Smith", "jane@example.com", "USER", true, "2023-06-01 08:45:00"),
            createSampleUser("user3", "Bob Johnson", "bob@example.com", "USER", false, "2023-05-28 15:20:00"),
            createSampleUser("user4", "Alice Williams", "alice@example.com", "USER", true, "2023-06-01 11:15:00")
        ));
        
        // Sample data for charts
        model.addAttribute("userActivityLabels", Arrays.asList("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"));
        model.addAttribute("userActivityData", Arrays.asList(65, 59, 80, 81, 56, 55, 40));
        model.addAttribute("userRolesData", Arrays.asList(1, 4));
        model.addAttribute("userStatusData", Arrays.asList(4, 1));
        
        // Sample recent activity
        model.addAttribute("recentActivity", Arrays.asList(
            createSampleActivity("Admin User logged in", "2023-06-01 10:00:00"),
            createSampleActivity("John Doe created invoice INV-001", "2023-06-01 09:45:00"),
            createSampleActivity("Jane Smith updated device DEV-001", "2023-06-01 09:30:00"),
            createSampleActivity("System backup completed", "2023-06-01 06:00:00"),
            createSampleActivity("Alice Williams processed invoice INV-002", "2023-06-01 08:15:00")
        ));
        
        model.addAttribute("pageTitle", "Users");
        model.addAttribute("pageSubtitle", "Manage users");
        
        return "users";
    }

    // Helper methods to create sample data objects
    private Object createSampleInvoice(String invoiceNo, String tin, String deviceId, double totalAmount, double taxAmount, String status) {
        return new Object() {
            public final String invoiceNo = invoiceNo;
            public final String tin = tin;
            public final String deviceId = deviceId;
            public final double totalAmount = totalAmount;
            public final double taxAmount = taxAmount;
            public final String status = status;
            public final java.util.Date invoiceDate = new java.util.Date();
        };
    }

    // Overloaded method for backward compatibility
    private Object createSampleInvoice(String invoiceNo, String tin, String deviceId, double totalAmount, double taxAmount) {
        return createSampleInvoice(invoiceNo, tin, deviceId, totalAmount, taxAmount, "PROCESSED");
    }

    private Object createSampleDevice(String deviceId, String macAddress, String tin, String deviceName, String deviceType, boolean isActive) {
        return new Object() {
            public final String deviceId = deviceId;
            public final String macAddress = macAddress;
            public final String tin = tin;
            public final String deviceName = deviceName;
            public final String deviceType = deviceType;
            public final String status = isActive ? "ACTIVE" : "INACTIVE";
            public final java.util.Date registrationDate = new java.util.Date();
        };
    }

    private Object createSampleTaxPayer(String tin, String taxPayerName, String businessName, String businessAddress, boolean isActive) {
        return new Object() {
            public final String tin = tin;
            public final String taxPayerName = taxPayerName;
            public final String businessName = businessName;
            public final String businessAddress = businessAddress;
            public final String status = isActive ? "ACTIVE" : "SUSPENDED";
            public final java.util.Date registrationDate = new java.util.Date();
        };
    }

    private Object createSampleTopTaxPayer(String tin, String taxPayerName, double revenue) {
        return new Object() {
            public final String tin = tin;
            public final String businessName = taxPayerName;
            public final double revenue = revenue;
        };
    }

    // Enhanced top taxpayer with invoice count
    private Object createSampleTopTaxPayerWithInvoiceCount(String tin, String businessName, int invoiceCount, double totalValue) {
        return new Object() {
            public final String tin = tin;
            public final String businessName = businessName;
            public final int invoiceCount = invoiceCount;
            public final double totalValue = totalValue;
        };
    }

    // Enhanced top taxpayer with tax amount
    private Object createSampleTopTaxPayerWithTax(String tin, String businessName, double revenue, double tax) {
        return new Object() {
            public final String tin = tin;
            public final String businessName = businessName;
            public final double revenue = revenue;
            public final double tax = tax;
        };
    }

    // Top selling items
    private Object createSampleItem(String name, int quantity, double revenue, double tax) {
        return new Object() {
            public final String name = name;
            public final int quantity = quantity;
            public final double revenue = revenue;
            public final double tax = tax;
        };
    }

    private Object createSampleReport(String period, int invoiceCount, double revenue, double tax, double growth) {
        return new Object() {
            public final String period = period;
            public final int invoiceCount = invoiceCount;
            public final double revenue = revenue;
            public final double tax = tax;
            public final double growth = growth;
        };
    }

    private Object createSampleUser(String username, String fullName, String email, String role, boolean enabled, String lastLoginStr) {
        return new Object() {
            public final String username = username;
            public final String fullName = fullName;
            public final String email = email;
            public final String role = role;
            public final boolean enabled = enabled;
            public final java.util.Date lastLogin = java.sql.Timestamp.valueOf(lastLoginStr.replace(" ", " "));
        };
    }

    private Object createSampleActivity(String description, String timestampStr) {
        return new Object() {
            public final String description = description;
            public final java.util.Date timestamp = java.sql.Timestamp.valueOf(timestampStr.replace(" ", " "));
        };
    }
}