package com.example.DemoMqCbolApplication.domain;

public class TransferResponse {

    private String status;
    private String cbolProtocol;

    public TransferResponse() {
    }

    public TransferResponse(String status, String cbolProtocol) {
        this.status = status;
        this.cbolProtocol = cbolProtocol;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCbolProtocol() {
        return cbolProtocol;
    }

    public void setCbolProtocol(String cbolProtocol) {
        this.cbolProtocol = cbolProtocol;
    }
}
