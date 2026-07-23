package com.github.rhafaelcosta.commerce.billingscheduler.infrastructure;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceProjection {

    private UUID id;
    private String paymentGatewayCode;

}