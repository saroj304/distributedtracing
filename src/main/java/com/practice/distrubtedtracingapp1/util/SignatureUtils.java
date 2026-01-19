package com.practice.distrubtedtracingapp1.util;

import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

@UtilityClass
@Slf4j
public class SignatureUtils {

    public String generateContentToBeSigned(String requestURI, String httpMethod, String clientUniqueId, String time,
                                            String body) {

        // Compose data to be signed : <HttpMethod> <RequestURI>
        //                             <ClientUniqueId>.<Time>.<RequestResponseBody>

        String firstLine = httpMethod + " " + requestURI;
        String secondLine = clientUniqueId + "." + time + "." + body;
        String contentToBeSigned = firstLine + "\n" + secondLine;
        log.info("Content to be signed : {} ", contentToBeSigned);
        return contentToBeSigned;
    }

}
