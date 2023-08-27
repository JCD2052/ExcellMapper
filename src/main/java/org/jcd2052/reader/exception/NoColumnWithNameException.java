package org.jcd2052.reader.exception;

public class NoColumnWithNameException extends RuntimeException {
    public NoColumnWithNameException(String message, Throwable cause) {
        super(message, cause);
    }
}
