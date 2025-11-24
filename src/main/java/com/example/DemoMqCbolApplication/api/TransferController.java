package com.example.DemoMqCbolApplication.api;

import com.example.DemoMqCbolApplication.domain.TransferRequest;
import com.example.DemoMqCbolApplication.domain.TransferResponse;
import com.example.DemoMqCbolApplication.domain.TransferService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {

    private final TransferService service;

    public TransferController(TransferService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TransferResponse> create(@RequestBody TransferRequest request) {
        TransferResponse response = service.transfer(request);
        return ResponseEntity.ok(response);
    }
}
