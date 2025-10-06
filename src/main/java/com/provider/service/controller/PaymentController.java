package com.provider.service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/paymentprovider")
public class PaymentController {
    
    @GetMapping("/payamount/{price}")
    public String payAmount(@PathVariable  int price) {
        return "Payment of "+ price + " Naira is successful";
    }
}
