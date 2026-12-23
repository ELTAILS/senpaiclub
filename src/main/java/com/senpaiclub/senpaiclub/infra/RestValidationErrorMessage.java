package com.senpaiclub.senpaiclub.infra;

import java.util.List;
import java.util.Map;

public class RestValidationErrorMessage {

    private int status;
    private Map<String, List<String>> erros;

    public RestValidationErrorMessage(int status, Map<String, List<String>> erros) {
        this.status = status;
        this.erros = erros;
    }

    public int getStatus() {
        return status;
    }

    public Map<String, List<String>> getErros() {
        return erros;
    }
}