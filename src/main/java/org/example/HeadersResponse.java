package org.example;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class HeadersResponse {

    @JsonProperty("headers")
    private Headers headers;

    public Headers getHeaders() {
        return headers;
    }

    public static class Headers {
        private String Accept;

        public String getAccept() {
            return Accept;
        }
    }
}