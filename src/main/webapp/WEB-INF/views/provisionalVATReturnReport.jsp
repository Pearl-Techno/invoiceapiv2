<%@page import="com.kenscorp.model.ProvisionalVAT"%>
<%@page import="com.kenscorp.common.Utils"%>
<%@page import="com.kenscorp.model.request.Invoice"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.kenscorp.model.Data"%>
<%@page import="com.google.gson.JsonParser"%>
<%@page import="com.google.gson.GsonBuilder"%>
<%@page import="com.google.gson.Gson"%>
<%@ page isELIgnored="false" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix = "fmt" uri = "http://java.sun.com/jsp/jstl/fmt" %>
    <style type="text/css">
    .elipsetext {
	  display: block;
	  overflow: hidden;
	  text-overflow: ellipsis;
	   display: -webkit-box;
	  -webkit-line-clamp: 5;
	  -webkit-box-orient: vertical;
	}
	
	.elipsetext:hover {
	  display: block;
	  overflow: hidden;	  
	}
    </style>  
<%
	Gson gson = new GsonBuilder().setPrettyPrinting().create();
	Gson gson1 = new GsonBuilder().serializeNulls().create();
	
	Gson gson2 = new Gson();
	JsonParser jsonParser = new JsonParser();
	//Iterable<Invoice> invoiceList = (Iterable<Invoice>)request.getAttribute("invoiceList");
	Iterable<ProvisionalVAT> provisionalVATList = (Iterable<ProvisionalVAT>)request.getAttribute("provisionalVATList");
	String tin = (String)request.getAttribute("tin");
	
	
%>
<div class="content-wrapper">
        <!-- Content Header (Page header) -->
        <section class="content-header">
          <h1>
            Provisional VAT Return
            <small>Report</small>
          </h1>
          <ol class="breadcrumb">
            <li><a href="./dashboard"><i class="fa fa-dashboard"></i> Home</a></li>
            <li><a href="./listjson">Reports</a></li>
            <li class="active">Provisional VAT Return</li>
          </ol>
        </section>
        
    <!-- Main content -->
        <section class="content">
          <div class="row">
            <div class="col-xs-12">
              <div class="box">
                <!-- <div class="box-header">
                  <h3 class="box-title">Invoice Data</h3>
                </div> --><!-- /.box-header -->
                <div class="box-body">
				<c:if test="${not empty provisionalVATList}">
                  <table id="example1" class="table table-bordered table-striped">
                    <thead>
                      <tr>
                        <th>Date</th>
                        <th>Total Sales Amt</th>
                        <th>Total Output Tax</th>
                        <th>Total Purchase Amt</th>
                        <th>Total Input Tax</th>                        
                      </tr>
                    </thead>
                    <tbody>
                    <!-- <span class="elipsetext"> -->
                    <% for(ProvisionalVAT provisionalVAT : provisionalVATList) { %>
                    	<tr>
                        <td><%=provisionalVAT.getMonthYear()%></td>
                        <td><a href="<%=provisionalVAT.getInvoiceUrl(tin)%>" >
                        	<fmt:formatNumber value = "<%=provisionalVAT.getTotalSalesAmt()%>" type = "currency" currencySymbol="" /></a></td>
                        <td><fmt:formatNumber value = "<%=provisionalVAT.getTotalOutputTax()%>" type = "currency" currencySymbol="" /></td>
                        <td><a href="<%=provisionalVAT.getPurchaseUrl(tin)%>" >
                        	<fmt:formatNumber value = "<%=provisionalVAT.getTotalPurchaseAmt()%>" type = "currency" currencySymbol="" /></a></td>
                        <td><fmt:formatNumber value = "<%=provisionalVAT.getTotalInputTax()%>" type = "currency" currencySymbol="" /></td>                                                
                      </tr>
                    <% } %>
                    <tfoot>
                      <tr>
                        <th>Date</th>
                        <th>Total Sales Amt</th>
                        <th>Total Output Tax</th>
                        <th>Total Purchase Amt</th>
                        <th>Total Input Tax</th>                                            
                      </tr>
                    </tfoot>
                  </table>
                  <div class="row pull-right">
                   	<nav aria-label="Page navigation" >
				        <ul class="pagination" id="pagination"></ul>
				    </nav>
				  </div>	    
                  </c:if>
                  <c:if test="${empty provisionalVATList}">
                  NO DATA
                  </c:if>                  
                </div><!-- /.box-body -->
              </div><!-- /.box -->
            </div><!-- /.col -->
          </div><!-- /.row -->
        </section><!-- /.content -->
      </div><!-- /.content-wrapper -->
    </div><!-- ./wrapper -->

    <script type="text/javascript">
    function initpage() {
    	window.pagObj = $('#pagination').twbsPagination({
    		totalPages: ${pageCount},
            visiblePages: 10,
            href:true,
            hideOnlyOnePage:true,
            pageVariable:'page',
            onPageClick: function (event, page) {
            	//console.info(page + ' (from options)');
            }
        }).on('page', function (event, page) {        	
        	//console.info(page + ' (from event listening)');
        });
    }
    </script>