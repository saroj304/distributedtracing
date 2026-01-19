package com.practice.distrubtedtracingapp1.util;

import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;

public class RestUtil {

    public static HttpComponentsClientHttpRequestFactory getRestFactory() {
        int connectTimeout = 5000; // milliseconds
        int readTimeout = 10000;   // milliseconds

        HttpComponentsClientHttpRequestFactory factory = new HttpComponentsClientHttpRequestFactory();
        factory.setConnectionRequestTimeout(connectTimeout);
        factory.setReadTimeout(readTimeout);
        return factory;
    }
}
