package com.kenscorp.model.response;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;


public class ResponseData implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	Response response;
	//List<Response> responseList;
	
	public ResponseData() {
		super();
		//responseList = new ArrayList<Response>();
	}
	
	
	

//	public List<Response> getResponseList() {
//		return responseList;
//	}




//	public void setResponseList(List<Response> responseList) {
//		this.responseList = responseList;
//	}



	@JsonProperty("RESPONSE")
	public Response getResponse() {
		return response;
	}




	public void setResponse(Response response) {
		this.response = response;
	}




	public static long getSerialversionuid() {
		return serialVersionUID;
	}




	/*public String getRequestStr() {
		
	ObjectMapper mapper = new ObjectMapper();
		mapper.enable(SerializationFeature.INDENT_OUTPUT);
		try {
			if(request==null){
				if(requestStr!=null){
					//request = mapper.readValue(requestStr, Request.class);					
				}
			}else{
				requestStr = mapper.writeValueAsString(request);
				//requestStr = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(request);
				
			}
			System.out.println(requestStr);
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return requestStr;
	}
*/

}