package com.fideljose.SpringMiscellaneousExamples.errors;

public class CustomeException extends Exception{

    private ErrorEstructure errorEstructure;

    public CustomeException(String message) {
        this.errorEstructure = new ErrorEstructure(message, "error", "500");
    }

    public CustomeException(ErrorEstructure errorEstructure) {
        this.errorEstructure = errorEstructure;
    }

    public CustomeException(String message, ErrorEstructure errorEstructure) {
        super(message);
        this.errorEstructure = errorEstructure;
    }

    public CustomeException(String message, Throwable cause, ErrorEstructure errorEstructure) {
        super(message, cause);
        this.errorEstructure = errorEstructure;
    }

    public ErrorEstructure getErrorEstructure() {
        return errorEstructure;
    }

    public void setErrorEstructure(ErrorEstructure errorEstructure) {
        this.errorEstructure = errorEstructure;
    }
}
