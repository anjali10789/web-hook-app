package com.example.demo;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.*;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;


public class RequestController {
private static final String url = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

private final RestTemplate template = new RestTemplate();

public void salary() throws RestClientException {
	Map<String,String>  map = new HashMap();
	
	map.put("name", "John Doe");
	map.put("regNo", "REG12347");
	map.put("email", "john@example.com");
	
	Map response = template.postForObject(url, map, Map.class);
	
	if (response==null) {
		System.out.println("Webhook response not found");
	}
	
	String webhook = null;
	String accessToken = null;
	String webhookurl = (String) response.get(webhook);
	String Token = (String) response.get(accessToken);
}

	HttpHeaders header = new HttpHeaders();
	header.setContentType(MediaType.APPLICATION_JSON);
	header.setBearerAuth(accessToken);
}



