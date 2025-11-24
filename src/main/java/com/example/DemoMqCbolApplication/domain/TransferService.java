package com.example.DemoMqCbolApplication.domain;

import com.example.DemoMqCbolApplication.infrastructure.mq.CbolMqGateway;
import org.springframework.stereotype.Service;

@Service
public class TransferService {


    private final CbolMqGateway cbolMqGateway;

    public TransferService(CbolMqGateway cbolMqGateway) {
        this.cbolMqGateway = cbolMqGateway;
    }

    public TransferResponse transfer(TransferRequest request) {
        return cbolMqGateway.sendTransfer(request);
    }
}
