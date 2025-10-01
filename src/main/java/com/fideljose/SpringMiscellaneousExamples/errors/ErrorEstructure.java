package com.fideljose.SpringMiscellaneousExamples.errors;

public record ErrorEstructure(
        String message,
        String severity,
        String code
) { }
