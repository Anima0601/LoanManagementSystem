package com.cg.exception;

import java.time.LocalDateTime;

public class ErrorResponse {
	 private String message;
	    private int statusCode;
	    private LocalDateTime timestamp = LocalDateTime.now();

	    public ErrorResponse(String message, int statusCode) {
	        this.message = message;
	        this.statusCode = statusCode;
	    }
		public String getMessage() {
			return message;
		}

		public int getStatusCode() {
			return statusCode;
		}

		public LocalDateTime getTimestamp() {
			return timestamp;
		}

}
