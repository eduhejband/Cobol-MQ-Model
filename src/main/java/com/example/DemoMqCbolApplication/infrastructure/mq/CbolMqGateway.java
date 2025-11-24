package com.example.DemoMqCbolApplication.infrastructure.mq;

import com.example.DemoMqCbolApplication.domain.TransferRequest;
import com.example.DemoMqCbolApplication.domain.TransferResponse;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
public class CbolMqGateway {

    private final JmsTemplate jmsTemplate;

    public CbolMqGateway(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public TransferResponse sendTransfer(TransferRequest request) {
        try {
            jmsTemplate.convertAndSend(MqConfig.CBOL_REQUEST_QUEUE, request);

            Object rawResponse = jmsTemplate.receiveAndConvert(MqConfig.CBOL_RESPONSE_QUEUE);

            if (rawResponse == null) {
                return new TransferResponse("ERROR", "CBOL-NO-RESPONSE");
            }

            if (rawResponse instanceof TransferResponse response) {
                return response;
            }

            return new TransferResponse("ERROR", "CBOL-INVALID-RESPONSE-TYPE");

        } catch (Exception e) {
            return new TransferResponse("ERROR", "CBOL-MQ-ERROR");
        }
    }
}
