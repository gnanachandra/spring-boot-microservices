package dev.gnanachandra.order_service.exceptions;

import dev.gnanachandra.order_service.dto.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(DownstreamServiceException.class)
    public ResponseEntity<ErrorResponse> handleDownstreamServiceException(DownstreamServiceException ex,
                                                                          HttpServletRequest request) {
        log.error("Downstream service error from {} with status {}",
                ex.getServiceName(), ex.getStatusCode(), ex);

        ErrorResponse body = baseErrorBuilder(HttpStatus.BAD_GATEWAY, request)
                .message("Failed while calling downstream service")
                .build();

        return ResponseEntity.status(HttpStatus.BAD_GATEWAY).body(body);
    }

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleOrderNotFoundException(OrderNotFoundException ex,
                                                                      HttpServletRequest request) {
        log.warn("Order not found: {}", ex.getMessage());

        ErrorResponse body = baseErrorBuilder(HttpStatus.NOT_FOUND, request)
                .message(ex.getMessage())
                .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex,
                                                                HttpServletRequest request) {
        log.error("Unhandled exception processing request", ex);

        ErrorResponse body = baseErrorBuilder(HttpStatus.INTERNAL_SERVER_ERROR, request)
                .message("Unexpected internal error. Please contact support if the problem persists.")
                .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }

    private ErrorResponse.ErrorResponseBuilder baseErrorBuilder(HttpStatus status, HttpServletRequest request) {
        return ErrorResponse.builder()
                .timestamp(Instant.now())
                .status(status.value())
                .error(status.getReasonPhrase())
                .path(request.getRequestURI())
                .traceId(MDC.get("traceId"))
                .spanId(MDC.get("spanId"));
    }
}

