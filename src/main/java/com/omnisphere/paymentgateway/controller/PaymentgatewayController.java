package com.omnisphere.paymentgateway.controller;

import org.springframework.web.bind.annotation.*;
import com.omnisphere.paymentgateway.client.AuthClient;
@RestController
@RequestMapping("/v2")
public class PaymentgatewayController {
    private final AuthClient authClient;
    public PaymentgatewayController(String unusedParam, AuthClient authClient) {
        this.authClient = authClient;
    }

    @GetMapping("/{id}")
    public String getPaymentgateway(String unusedParam, @PathVariable String id) {
        String authData = authClient.fetchAuth(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
