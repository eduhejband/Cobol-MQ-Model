package com.example.DemoMqCbolApplication.infrastructure.mq;

public final class MqConfig {

    private MqConfig() {
    }

    public static final String CBOL_REQUEST_QUEUE = "CBOL.TRANSFER.IN";
    public static final String CBOL_RESPONSE_QUEUE = "CBOL.TRANSFER.OUT";
}
