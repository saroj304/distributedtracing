package com.practice.distrubtedtracingapp1.clent;

import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Service
public class DistributedTracingClient {

    private final RestTemplate restTemplate;

    public DistributedTracingClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String makeHttpPost() {

        String url = "http://localhost:8087/api/trace";

        try {
            HttpEntity<Void> entity = null;

            ResponseEntity<String> response =
                    restTemplate.exchange(
                            url,
                            HttpMethod.POST,
                            entity,
                            new ParameterizedTypeReference<String>() {}
                    );

            return response.getBody();

        } catch (Exception e) {
            log.error("Error while calling service", e);
            return null;
        }
    }
}
