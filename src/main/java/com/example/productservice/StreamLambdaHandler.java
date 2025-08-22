package com.example.productservice;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

import com.amazonaws.serverless.exceptions.ContainerInitializationException;
import com.amazonaws.serverless.proxy.model.AwsProxyRequest;
import com.amazonaws.serverless.proxy.model.AwsProxyResponse;
import com.amazonaws.serverless.proxy.spring.SpringBootLambdaContainerHandler;
import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestStreamHandler;

public class StreamLambdaHandler implements RequestStreamHandler {

	private static SpringBootLambdaContainerHandler<AwsProxyRequest, AwsProxyResponse> handler;

	static {
		try {
			// Initialize the handler with your Spring Boot application class
			handler = SpringBootLambdaContainerHandler.getAwsProxyHandler(ProductServiceApplication.class);
		} catch (ContainerInitializationException e) {
			// If any exceptions occur during initialization, re-throw them as runtime
			// exceptions
			e.printStackTrace();
			throw new RuntimeException("Could not initialize Spring Boot application", e);
		}
	}

	@Override
	public void handleRequest(InputStream inputStream, OutputStream outputStream, Context context) throws IOException {
		// Proxy the request to the Spring Boot application
		handler.proxyStream(inputStream, outputStream, context);
	}

}
