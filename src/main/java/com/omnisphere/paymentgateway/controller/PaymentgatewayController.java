package com.omnisphere.paymentgateway.controller;

import org.springframework.web.bind.annotation.*;
import com.omnisphere.paymentgateway.client.AuthClient;
@RestController
@RequestMapping("/paymentgateway")
public class PaymentgatewayController {
    private final AuthClient authClient;
    public PaymentgatewayController(AuthClient authClient) {
        this.authClient = authClient;
    }

    @GetMapping("/{id}")
    public String getPaymentgateway(@PathVariable String id) {
        String authData = authClient.fetchAuth(id);        return "payment-gateway data for ID: " + id;
    }
}
