<%@page import="java.util.Calendar"%>
<%@page import="com.kenscorp.model.TaxPayer"%>
<%@page import="com.kenscorp.common.Utils"%>
<%@page import="com.kenscorp.model.request.Invoice"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.kenscorp.model.Data"%>
<%@page import="com.google.gson.JsonParser"%>
<%@page import="com.google.gson.GsonBuilder"%>
<%@page import="com.google.gson.Gson"%>
<%@ page isELIgnored="false" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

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
	Iterable<TaxPayer> taxpayerList = (Iterable<TaxPayer>)request.getAttribute("taxpayerList");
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
          	<div class="col-xs-4">
          	 <form:form method="post" modelAttribute="reportCriteriaForm" action="provisionalVATReturnReport">
          	  	<div class="form-group has-feedback">
          	  		<%-- 
          	  		<xform:select placeholder="TIN" path="tin" items="${tinList}" />
          	  		--%>
          	  		<form:input placeholder="TIN" path="tin" />
	          		<form:input placeholder="Year" path="year" />
	          		<form:select placeholder="Month" path="month" >
	          			<form:option value="1">Jan</form:option>
	          			<form:option value="2">Feb</form:option>
	          			<form:option value="3">Mar</form:option>
	          			<form:option value="4">Apr</form:option>
	          			<form:option value="5">May</form:option>
	          			<form:option value="6">Jun</form:option>
	          			<form:option value="7">July</form:option>
	          			<form:option value="8">Aug</form:option>
	          			<form:option value="9">Sep</form:option>
	          			<form:option value="10">Oct</form:option>
	          			<form:option value="11">Nov</form:option>
	          			<form:option value="12">Dec</form:option>	          			
	          		</form:select>
	          		
	          		           	
	          	</div>
	          	<div class="row">
	            	<div class="col-xs-4">
	              		<button type="submit" class="btn btn-primary btn-block btn-flat">Submit</button>
	            	</div><!-- /.col -->
	          	</div>	          
	        </form:form>
	        </div>
          </div><!-- /.row -->
        </section><!-- /.content -->
      </div><!-- /.content-wrapper -->
</div><!-- ./wrapper -->

    <script type="text/javascript">
    function initpage() {
    	
    }
    </script>