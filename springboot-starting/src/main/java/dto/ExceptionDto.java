package dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.web.ErrorResponse;

import java.time.Instant;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExceptionDto {
private Instant timestamp;
private int status;
private String error;
private String message;
private String path;
private String errorCode;
private List<String> details;

    public ExceptionDto(Instant timestamp, int status, String error, String message, String path) {
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
    }

    public ExceptionDto(Instant timestamp, int status, String error, String message, String path, String errorCode, List<String> details) {
        this(timestamp,status,error,message,path);
        this.errorCode=errorCode;
        this.details=details;

    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public int getStatus() {
        return status;
    }

    public String getError() {
        return error;
    }

    public String getMessage() {
        return message;
    }

    public String getPath() {
        return path;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public List<String> getDetails() {
        return details;
    }
}