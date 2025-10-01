package com.fideljose.SpringMiscellaneousExamples.config;

public class ConditionalOnPropertyTest {

    private String algo;

    public ConditionalOnPropertyTest(String algo) {
        this.algo = algo;
    }

    public String getAlgo() {
        return algo;
    }

    public void setAlgo(String algo) {
        this.algo = algo;
    }
}
