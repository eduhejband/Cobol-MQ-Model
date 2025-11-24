package com.example.DemoMqCbolApplication.cbol;

import com.example.DemoMqCbolApplication.domain.TransferRequest;
import com.example.DemoMqCbolApplication.domain.TransferResponse;
import com.example.DemoMqCbolApplication.infrastructure.mq.MqConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

@Component
public class CbolSimulatorListener {

    private static final Logger log = LoggerFactory.getLogger(CbolSimulatorListener.class);

    private final JmsTemplate jmsTemplate;

    public CbolSimulatorListener(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    @JmsListener(destination = MqConfig.CBOL_REQUEST_QUEUE)
    public void processTransfer(TransferRequest request) {

        try {
            log.info("CBOL recebeu transferência: {} -> {} valor {}",
                    request.getAccountFrom(),
                    request.getAccountTo(),
                    request.getAmount());

            String status;
            if (request.getAmount() != null &&
                    request.getAmount().compareTo(new BigDecimal("10000")) > 0) {
                status = "REJECTED";
            } else {
                status = "APPROVED";
            }

            String protocol = "CBOL-" + UUID.randomUUID();

            TransferResponse response = new TransferResponse(status, protocol);

            jmsTemplate.convertAndSend(MqConfig.CBOL_RESPONSE_QUEUE, response);

            log.info("CBOL respondeu com status {} e protocolo {}", status, protocol);

        } catch (Exception e) {
            log.error("Erro ao processar mensagem no CBOL fake", e);
        }
    }
}
