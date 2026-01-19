package com.practice.distrubtedtracingapp1.config;

import com.practice.distrubtedtracingapp1.util.RSAUtils;
import com.practice.distrubtedtracingapp1.util.SignatureUtils;
import com.practice.distrubtedtracingapp1.util.TimestampUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingResponseWrapper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Service
@Slf4j
@RequiredArgsConstructor
public class SignatureFilter extends OncePerRequestFilter {


    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws IOException {

        // Wrap request to allow multiple reads
        CachedBodyHttpServletRequest wrappedRequest = new CachedBodyHttpServletRequest(request);
        ContentCachingResponseWrapper wrappedResponse = new ContentCachingResponseWrapper(response);

        try {
            // 1. Extract headers
            String clientId = request.getHeader("X-Client-Id");
            String signature = request.getHeader("X-Signature");
            String timestamp = request.getHeader("X-Timestamp");

            if (clientId == null || signature == null || timestamp == null) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing headers");
                return;
            }
            byte[] requestBody = wrappedRequest.getInputStream().readAllBytes();
            log.info("Actual Request body :: {}", new String(requestBody, StandardCharsets.UTF_8));

            String compactJson = new String(requestBody, StandardCharsets.UTF_8);

            compactJson = compactJson.replaceAll("\\s+(?=([^\"\\\\]*\"[^\"\\\\]*\")*[^\"\\\\]*$)", "");
            log.info("Request Body : {}", compactJson);

            // 4. Verify using client's public key
//            ApiKey clientKey = keyRepo.findByClientKey(clientId);
             String clientKey="ime-remit";


            if (clientKey == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Invalid client key");
                return;
            }


            String data = SignatureUtils.generateContentToBeSigned(request.getRequestURI(), request.getMethod(),
                   clientKey, timestamp, compactJson);

            log.info("Data Composed {} ", data);
            String publicKey="MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA07B626fQQNo3vUH8pGEHM+n6JV8f0esRa/5L0JTAM7U5wUf/+SfJdQOD+BoZlrfRjYfPS6vfAcSr3P2STEFDLxTvspamol0WVWO3l+IIrPoxH0jklMkIHqQjnuu+gQXH1zebL3GNJJy7dxlllj7rnZOZW4/+RzuNSEwYwYmJuzis/oOM8zNhB4nNGlNLNx3dIEfX/6USbDi4k0yOKoBIJqB85l2dej4uv+XHIfhJxqVMI4G+4fbl1mlOaWHb9qkNs3VGr1MLp91A6PCA0RotPoyIJPpajY+Jq19EVt9IHj6jFj+T4fLoZ8v9YY6h5yMBlCtOY7UhFD18TFWYlyZG6wIDAQAB";
            boolean valid = RSAUtils.verifySignature(data, signature, publicKey);

            if (!valid) {
                log.info("Signature invalid");
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "Invalid signature");
                return;
            }

            // Proceed with the filter chain so request/response are populated
            filterChain.doFilter(wrappedRequest, wrappedResponse);


            // 5. Read response body
            byte[] responseArray = wrappedResponse.getContentAsByteArray();
            String responseBody = new String(responseArray, StandardCharsets.UTF_8);

            responseBody = responseBody.replaceAll("\\s+(?=([^\"\\\\]*\"[^\"\\\\]*\")*[^\"\\\\]*$)", "");
            log.info("Response Body : {}", responseBody);

            String responseTimeStr = TimestampUtil.getCurrentTimestamp();

            String serverClientKey = "SCT-SMARTPAY";

            // 7. Create canonical response string
            String composeResponseData = SignatureUtils
                    .generateContentToBeSigned(request.getRequestURI(), request.getMethod(), serverClientKey,
                            responseTimeStr, responseBody);

            log.info("Response data composed : {} ", composeResponseData);

//            String responseSignature = RSAUtils.signData(composeResponseData, clientKey.getServerPrivateKey());

            // 9. Add response headers
//            response.setHeader("X-Server-Signature", responseSignature);
            response.setHeader("X-Timestamp", responseTimeStr);
            response.setHeader("X-Client-Id", serverClientKey);

            // 10. Write final body back
            wrappedResponse.copyBodyToResponse();

        } catch (Exception e) {
            log.error("Exception while validating signature : {} ", e.getMessage());
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Signature processing failed");
        }
    }
}

