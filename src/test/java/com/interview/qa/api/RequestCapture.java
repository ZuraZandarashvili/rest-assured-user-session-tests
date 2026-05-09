package com.interview.qa.api;

import io.restassured.filter.Filter;
import io.restassured.http.Header;
import io.restassured.specification.FilterableRequestSpecification;

import java.util.HashMap;
import java.util.Map;

public class RequestCapture {
    private final Map<String, String> headers = new HashMap<>();

    public Filter captureHeader(String headerName) {
        return (requestSpec, responseSpec, context) -> {
            headers.put(headerName, headerValue(requestSpec, headerName));
            return context.next(requestSpec, responseSpec);
        };
    }

    public String lastHeader(String headerName) {
        return headers.get(headerName);
    }

    private String headerValue(FilterableRequestSpecification requestSpec, String name) {
        Header header = requestSpec.getHeaders().get(name);
        return header == null ? null : header.getValue();
    }
}
