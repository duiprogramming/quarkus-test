package com.dui.router;

import org.apache.camel.builder.endpoint.EndpointRouteBuilder;

public class Main extends EndpointRouteBuilder {

	@Override
	public void configure() throws Exception {
		from(timer("mainTimer").repeatCount(1))
	        .routeId("mainTimer")
	        .log("Start mainTimer router...")
	
	        // Step 1: Fetch data
	        .setBody(constant("hello world"))
	
	        // Step 2: Transform
	        .transform(simple("${body.toUpperCase()}"))
	
	        // Step 3: Send to API
	        .to("https://webhook.site/c6117270-121e-4717-a64a-87387bed2355")
	
	        // Step 4: Response from API
	        .log("Message processed: ${body}")
	        
		.end(); // End router
	}
	
}