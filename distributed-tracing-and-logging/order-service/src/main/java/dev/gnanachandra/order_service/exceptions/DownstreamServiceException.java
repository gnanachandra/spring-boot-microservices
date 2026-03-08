package dev.gnanachandra.order_service.exceptions;

import lombok.Getter;

@Getter
public class DownstreamServiceException extends RuntimeException {

    private final String serviceName;
    private final int statusCode;
    private final String responseBody;

    public DownstreamServiceException(String serviceName, int statusCode, String message, String responseBody, Throwable cause) {
        super(message, cause);
        this.serviceName = serviceName;
        this.statusCode = statusCode;
        this.responseBody = responseBody;
    }

    public DownstreamServiceException(String serviceName, int statusCode, String message, String responseBody) {
        this(serviceName, statusCode, message, responseBody, null);
    }
}

